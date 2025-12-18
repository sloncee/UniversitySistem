package vsu.csf.dorofeyeva_s_v.model;

/**
 * Административный сотрудник
 */
public class AdministrativeEmployee extends Employee {
    /**
     * @param ssNo
     * @param name
     * @param email
     */
    public AdministrativeEmployee(int ssNo, String name, String email) {
        super(ssNo, name, email);
    }

    @Override
    public String getEmployeeInfo() {
        return "AdministrativeEmployee{" +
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