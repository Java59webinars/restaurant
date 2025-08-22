package restaurant.staff;

import java.util.ArrayList;

/** Шеф-повар: «суперспециализация» — умеет всё. В системе допускается только один. */
public class Chef extends Employee {
    public Chef(String id, String name) {
        super(id, name, new ArrayList<>()); // список спец. для шефа не обязателен
    }

    @Override
    public boolean canCook(Specialization spec) {
        return true; // шеф может всё
    }
}
