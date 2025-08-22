package restaurant.staff;

import java.util.ArrayList;
import java.util.Objects;

/** Линейный повар: 1+ специализаций. Смена ведётся в StaffRoster (отдельный список ID). */
public class Cook extends Employee {

    public Cook(String id, String name, ArrayList<Specialization> specs) {
        super(id, name, Objects.requireNonNull(specs, "specs"));
        if (specs.isEmpty()) {
            throw new IllegalArgumentException("Cook must have at least one specialization");
        }
    }

    @Override
    public boolean canCook(Specialization spec) {
        if (spec == null) return false;
        for (Specialization s : getSpecializations()) {
            if (s == spec) return true;
        }
        return false;
    }
}
