package vsu.csf.dorofeyeva_s_v.model;

/**
 * Абстрактный класс для сотрудников
 */
public abstract class Employee {
    private int ssNo;
    private String name;
    private String email;

    /**
     * Конструктор Employee
     * @param ssNo социальный номер
     * @param name имя
     * @param email email
     */
    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        University.incrementEmployeeCounter();
    }

    public abstract String getEmployeeInfo();

    public int getSsNo() {
        return ssNo;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}