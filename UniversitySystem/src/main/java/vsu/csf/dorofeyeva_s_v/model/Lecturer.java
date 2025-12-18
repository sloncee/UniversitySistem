package vsu.csf.dorofeyeva_s_v.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Преподаватель
 */
public class Lecturer extends ResearchAssociate {
    private List<Course> courses;

    /**
     * @param ssNo
     * @param name
     * @param email
     * @param fieldOfStudy
     */
    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    @Override
    public String getEmployeeInfo() {
        return "Преподаватель: " + getName() +
                ", область: " + getFieldInfo() +
                ", курсов: " + courses.size();
    }
}