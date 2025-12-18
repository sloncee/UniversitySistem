package vsu.csf.dorofeyeva_s_v.model;

import java.util.ArrayList;
import java.util.List;

public class University {
    private String name;
    private List<Faculty> faculties;
    private static int employeeCounter;

    /**
     * @param name
     */
    public University(String name) {
        this.name = name;
        this.faculties = new ArrayList<>();
        this.employeeCounter = 0;
    }

    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public static void incrementEmployeeCounter() {
        employeeCounter++;
    }

    public static int getEmployeeCount() {
        return employeeCounter;
    }

    public String getUniversityInfo() {
        return "Университет: " + name + ", факультетов: " + faculties.size() +
                ", сотрудников: " + employeeCounter;
    }
}