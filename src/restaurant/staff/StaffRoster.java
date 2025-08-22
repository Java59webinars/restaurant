package restaurant.staff;

import java.util.ArrayList;

/**
 * Кадровый учёт + список текущей смены.
 * - hiredCooks: все принятые повара (HR-реестр)
 * - onDutyCookIds: список ID поваров, которые сейчас на смене
 * - chef: единственный шеф (может быть null, если не назначен)
 */
public class StaffRoster {
    Chef chef; // допускается null, пока шеф не назначен

    // HR-реестр всех поваров (не только на смене)
    final ArrayList<Cook> hiredCooks = new ArrayList<>();

    // Кто сейчас на смене (ID поваров из hiredCooks)
    final ArrayList<String> onDutyCookIds = new ArrayList<>();

    public Chef getChef() { return chef; }

    public ArrayList<Cook> getHiredCooksCopy() {
        return new ArrayList<>(hiredCooks);
    }

    public ArrayList<String> getOnDutyCookIdsCopy() {
        return new ArrayList<>(onDutyCookIds);
    }
}
