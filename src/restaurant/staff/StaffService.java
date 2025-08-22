package restaurant.staff;

import java.util.ArrayList;
import java.util.Objects;

/** Простейшая in-memory реализация на ArrayList. */
public class StaffService extends StaffServiceBase {

    private final StaffRoster roster = new StaffRoster();

    /* ================= Chef ================= */

    @Override
    public void setChef(Chef chef) {
        Objects.requireNonNull(chef, "chef");
        if (roster.chef == null) {
            roster.chef = chef;
        } else if (!roster.chef.getId().equals(chef.getId())) {
            throw new IllegalStateException("Chef already exists with id=" + roster.chef.getId());
        } else {
            // id совпал — обновляем данные (например, имя)
            roster.chef = chef;
        }
    }

    @Override
    public Chef getChef() {
        return roster.chef; // может быть null, если не назначен
    }

    @Override
    public void clearChef() {
        roster.chef = null;
    }

    /* ================= HR ================= */

    @Override
    public void hireCook(Cook cook) {
        Objects.requireNonNull(cook, "cook");
        for (Cook c : roster.hiredCooks) {
            if (c.getId().equals(cook.getId())) {
                throw new IllegalArgumentException("Cook id already used: " + cook.getId());
            }
        }
        roster.hiredCooks.add(cook);
    }

    @Override
    public boolean fireCookById(String cookId) {
        if (cookId == null) return false;
        // убрать из смены, если был
        removeFromOnDuty(cookId);
        for (int i = 0; i < roster.hiredCooks.size(); i++) {
            if (roster.hiredCooks.get(i).getId().equals(cookId)) {
                roster.hiredCooks.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public ArrayList<Cook> getAllHiredCooks() {
        return roster.getHiredCooksCopy();
    }

    @Override
    public boolean addSpecialization(String cookId, Specialization spec) {
        Cook c = findCookById(cookId);
        if (c == null || spec == null) return false;

        ArrayList<Specialization> specs = c.getSpecializations();
        for (Specialization s : specs) if (s == spec) return false; // уже есть
        return c.addSpecializationInternal(spec);
    }

    @Override
    public boolean removeSpecialization(String cookId, Specialization spec) {
        Cook c = findCookById(cookId);
        if (c == null || spec == null) return false;

        ArrayList<Specialization> specs = c.getSpecializations();
        if (specs.size() <= 1 && specs.contains(spec)) {
            throw new IllegalArgumentException("Cook must keep at least one specialization");
        }
        return c.removeSpecializationInternal(spec);
    }

    /* ================= Shift (onDutyCookIds) ================= */

    @Override
    public boolean startShift(String cookId) {
        Cook c = findCookById(cookId);
        if (c == null) return false; // нельзя вывести на смену не нанятого
        if (!containsId(roster.onDutyCookIds, cookId)) {
            roster.onDutyCookIds.add(cookId);
            return true;
        }
        return false;
    }

    @Override
    public boolean endShift(String cookId) {
        return removeFromOnDuty(cookId);
    }

    @Override
    public boolean isOnDuty(String cookId) {
        if (cookId == null) return false;
        return containsId(roster.onDutyCookIds, cookId);
    }

    @Override
    public ArrayList<Cook> getOnDutyCooks() {
        ArrayList<Cook> out = new ArrayList<>();
        for (String id : roster.getOnDutyCookIdsCopy()) {
            Cook c = findCookById(id);
            if (c != null) out.add(c);
        }
        return out;
    }

    @Override
    public ArrayList<Cook> getOnDutyBySpec(Specialization spec) {
        ArrayList<Cook> out = new ArrayList<>();
        if (spec == null) return out;
        for (String id : roster.onDutyCookIds) {
            Cook c = findCookById(id);
            if (c != null && c.canCook(spec)) out.add(c);
        }
        return out;
    }

    @Override
    public boolean hasCookFor(Specialization spec) {
        if (spec == null) return false;
        for (String id : roster.onDutyCookIds) {
            Cook c = findCookById(id);
            if (c != null && c.canCook(spec)) return true;
        }
        return false;
    }

    @Override
    public ArrayList<Specialization> getAvailableSpecsExcludeChef() {
        ArrayList<Specialization> specs = new ArrayList<>();
        for (String id : roster.onDutyCookIds) {
            Cook c = findCookById(id);
            if (c == null) continue;
            ArrayList<Specialization> cs = c.getSpecializations();
            for (Specialization s : cs) {
                if (!specs.contains(s)) specs.add(s);
            }
        }
        return specs;
    }

    /* ================= Helpers ================= */

    private Cook findCookById(String cookId) {
        if (cookId == null) return null;
        for (Cook c : roster.hiredCooks) {
            if (c.getId().equals(cookId)) return c;
        }
        return null;
    }

    private boolean removeFromOnDuty(String cookId) {
        if (cookId == null) return false;
        for (int i = 0; i < roster.onDutyCookIds.size(); i++) {
            if (roster.onDutyCookIds.get(i).equals(cookId)) {
                roster.onDutyCookIds.remove(i);
                return true;
            }
        }
        return false;
    }

    private boolean containsId(ArrayList<String> ids, String target) {
        for (String id : ids) if (id.equals(target)) return true;
        return false;
    }
}
