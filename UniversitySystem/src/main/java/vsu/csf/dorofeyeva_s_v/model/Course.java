package vsu.csf.dorofeyeva_s_v.model;

/**
 * Курс
 */
public class Course {
    private int id;
    private String name;
    private float hours;

    /**
     * @param id
     * @param name
     * @param hours
     */
    public Course(int id, String name, float hours) {
        this.id = id;
        this.name = name;
        this.hours = hours;
    }

    public String getCourseInfo() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", hours=" + hours +
                '}';
    }
}