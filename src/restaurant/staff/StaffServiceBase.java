package restaurant.staff;

import java.util.ArrayList;

/**
 * Абстрактный контракт для работы с персоналом.
 * Студентам вместо интерфейса — абстрактный класс.
 */
public abstract class StaffServiceBase {

    /* ---- Chef (единственный) ---- */
    public abstract void setChef(Chef chef);     // если уже есть другой id — ошибка
    public abstract Chef getChef();              // может вернуть null
    public abstract void clearChef();

    /* ---- HR-учёт поваров ---- */
    public abstract void hireCook(Cook cook);            // уникальность по id
    public abstract boolean fireCookById(String cookId); // снимает и со смены, если был
    public abstract ArrayList<Cook> getAllHiredCooks();  // копия списка

    public abstract boolean addSpecialization(String cookId, Specialization spec);
    public abstract boolean removeSpecialization(String cookId, Specialization spec); // нельзя удалить последнюю

    /* ---- Смена (отдельный список ID) ---- */
    public abstract boolean startShift(String cookId);   // добавляет id в onDutyCookIds
    public abstract boolean endShift(String cookId);     // удаляет id из onDutyCookIds
    public abstract boolean isOnDuty(String cookId);

    public abstract ArrayList<Cook> getOnDutyCooks();               // по onDutyCookIds
    public abstract ArrayList<Cook> getOnDutyBySpec(Specialization spec);
    public abstract boolean hasCookFor(Specialization spec);        // без учёта шефа
    public abstract ArrayList<Specialization> getAvailableSpecsExcludeChef();
}
