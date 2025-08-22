package restaurant.app;

import restaurant.staff.*;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        StaffService staff = new StaffService();

        // 1) Назначаем шефа (он один на систему)
        Chef chef = new Chef("chef-1", "Гордон Рамзи");
        staff.setChef(chef);
//        Chef chefVictim = new Chef("chef-1", "Джой Рамзи");
//        staff.setChef(chefVictim);

        // 2) Нанимаем поваров (HR-учёт)
        Cook mario = new Cook("cook-1", "Марио", specs(Specialization.PIZZA));
        Cook boris = new Cook("cook-2", "Борис", specs(Specialization.GRILL));
        Cook alisa = new Cook("cook-3", "Алиса", specs(Specialization.PIZZA, Specialization.PASTRY));

        staff.hireCook(mario);
        staff.hireCook(boris);
        staff.hireCook(alisa);

        System.out.println("=== После найма (HR-реестр) ===");
        printHired(staff);

        // 3) Открываем смену: выведем Марио и Алису (повара PIZZA, PASTRY)
        staff.startShift("cook-1"); // Марио
        staff.startShift("cook-3"); // Алиса

        System.out.println("\n=== На смене (старт) ===");
        printOnDuty(staff);
        printAvailableSpecs(staff);

        // 4) Алиса уходит со смены
        staff.endShift("cook-3");

        System.out.println("\n=== Алиса ушла со смены ===");
        printOnDuty(staff);
        printAvailableSpecs(staff);

        // 5) Выводим Бориса (GRILL) на смену
        staff.startShift("cook-2");

        System.out.println("\n=== Борис вышел на смену ===");
        printOnDuty(staff);
        printAvailableSpecs(staff);

        // 6) Покажем добавление/удаление специализаций
        System.out.println("\n=== Добавим Борису PASTRY ===");
        staff.addSpecialization("cook-2", Specialization.PASTRY);
        printCook(staff, "cook-2");

        System.out.println("\n=== Попробуем удалить у Марио последнюю специализацию (ожидаем ошибку) ===");
        try {
            staff.removeSpecialization("cook-1", Specialization.PIZZA); // у Марио единственная
            System.out.println("Удаление прошло (неожиданно)");
        } catch (IllegalArgumentException ex) {
            System.out.println("Ожидаемая ошибка: " + ex.getMessage());
        }

        // 7) Увольняем Бориса (он также снимется со смены)
        System.out.println("\n=== Уволим Бориса ===");
        staff.fireCookById("cook-2");
        printHired(staff);
        printOnDuty(staff);
        printAvailableSpecs(staff);

        System.out.println("\nГотово ✅");
    }

    /* ---------------- helpers ---------------- */

    private static ArrayList<Specialization> specs(Specialization... arr) {
        ArrayList<Specialization> list = new ArrayList<>();
        for (Specialization s : arr) list.add(s);
        return list;
    }

    private static void printHired(StaffService staff) {
        ArrayList<Cook> all = staff.getAllHiredCooks();
        System.out.println("Всего нанято: " + all.size());
        for (Cook c : all) {
            System.out.println(" - " + c.getId() + " | " + c.getName() + " | " + c.getSpecializations());
        }
        Chef chef = staff.getChef();
        System.out.println("Шеф: " + (chef == null ? "не назначен" : chef.getId() + " | " + chef.getName()));
    }

    private static void printOnDuty(StaffService staff) {
        ArrayList<Cook> onDuty = staff.getOnDutyCooks();
        System.out.println("На смене повара: " + onDuty.size());
        for (Cook c : onDuty) {
            System.out.println(" - " + c.getId() + " | " + c.getName() + " | " + c.getSpecializations());
        }
    }

    private static void printAvailableSpecs(StaffService staff) {
        ArrayList<Specialization> specs = staff.getAvailableSpecsExcludeChef();
        System.out.println("Доступные специализации (без шефа): " + specs);
        System.out.println("Есть PIZZA? " + staff.hasCookFor(Specialization.PIZZA));
        System.out.println("Есть PASTRY? " + staff.hasCookFor(Specialization.PASTRY));
        System.out.println("Есть GRILL? " + staff.hasCookFor(Specialization.GRILL));
    }

    private static void printCook(StaffService staff, String cookId) {
        ArrayList<Cook> all = staff.getAllHiredCooks();
        for (Cook c : all) {
            if (c.getId().equals(cookId)) {
                System.out.println(c.getId() + " | " + c.getName() + " | " + c.getSpecializations());
                return;
            }
        }
        System.out.println("Повар " + cookId + " не найден");
    }
}
