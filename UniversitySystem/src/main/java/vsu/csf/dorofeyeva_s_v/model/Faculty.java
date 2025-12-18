package vsu.csf.dorofeyeva_s_v.model;

import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private Dean dean;
    private List<Institute> institutes;

    /**
     * @param name
     */
    public Faculty(String name) {
        this.name = name;
        this.institutes = new ArrayList<>();
    }

    public void setDean(Dean dean) {
        this.dean = dean;
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
    }

    public String getFacultyInfo() {
        String deanName = (dean != null) ? dean.getName() : "не назначен";
        return "Факультет: " + name + ", декан: " + deanName +
                ", кафедр: " + institutes.size();
    }

    public String getName() {
        return name;
    }
}