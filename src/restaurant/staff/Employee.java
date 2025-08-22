package restaurant.staff;

import java.util.ArrayList;
import java.util.Objects;

/** Абстрактный сотрудник кухни: имя + список специализаций. */
public abstract class Employee {
    private final String id;
    private final String name;
    private final ArrayList<Specialization> specializations = new ArrayList<>();

    protected Employee(String id, String name, ArrayList<Specialization> specs) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        if (id.isBlank() || name.isBlank()) {
            throw new IllegalArgumentException("id/name must be non-blank");
        }
        if (specs != null) {
            for (Specialization s : specs) {
                if (s == null) continue;
                if (!specializations.contains(s)) specializations.add(s);
            }
        }
    }

    public String getId() { return id; }
    public String getName() { return name; }

    /** Копия списка (внешние изменения не повлияют на внутреннее состояние). */
    public ArrayList<Specialization> getSpecializations() {
        return new ArrayList<>(specializations);
    }

    /** Может ли готовить по спец.? (шеф — всегда true; повар — см. Cook). */
    public abstract boolean canCook(Specialization spec);

    /* package-private: сервис в том же пакете может звать эти методы */
    boolean addSpecializationInternal(Specialization spec) {
        Objects.requireNonNull(spec, "spec");
        if (!specializations.contains(spec)) {
            specializations.add(spec);
            return true;
        }
        return false;
    }

    boolean removeSpecializationInternal(Specialization spec) {
        Objects.requireNonNull(spec, "spec");
        return specializations.remove(spec);
    }

    @Override
    public String toString() {
        return  "{id='" + id + "', name='" + name +
                "', specs=" + specializations + "}";
    }
}
