package vsu.csf.dorofeyeva_s_v.model;

/**
 * Декан
 */
public class Dean extends Employee {
    /**
     * Конструктор декана
     * @param ssNo социальный номер
     * @param name имя
     * @param email email
     */
    public Dean(int ssNo, String name, String email) {
        super(ssNo, name, email);
    }

    @Override
    public String getEmployeeInfo() {
        return "Dean{" +
                "ssNo=" + getSsNo() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                '}';
    }

    // Геттеры для доступа к приватным полям родителя
    public int getSsNo() {
        return super.getSsNo();
    }

    public String getName() {
        return super.getName();
    }

    public String getEmail() {
        return super.getEmail();
    }
}