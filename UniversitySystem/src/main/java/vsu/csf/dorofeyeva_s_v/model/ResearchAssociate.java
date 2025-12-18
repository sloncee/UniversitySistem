package vsu.csf.dorofeyeva_s_v.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Научный сотрудник
 */
public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private List<Institute> institutes;
    private List<Participation> participations;

    /**
     * @param ssNo
     * @param name
     * @param email
     * @param fieldOfStudy
     */
    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
        this.institutes = new ArrayList<>();
        this.participations = new ArrayList<>();
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
        institute.addResearcher(this);
    }

    public void addParticipation(Participation participation) {
        participations.add(participation);
    }

    public String getFieldInfo() {
        return fieldOfStudy;
    }

    @Override
    public String getEmployeeInfo() {
        return "Научный сотрудник: " + getName() +
                ", область: " + fieldOfStudy +
                ", кафедр: " + institutes.size() +
                ", проектов: " + participations.size();
    }
}