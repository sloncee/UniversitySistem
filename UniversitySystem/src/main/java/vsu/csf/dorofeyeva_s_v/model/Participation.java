package vsu.csf.dorofeyeva_s_v.model;

public class Participation {
    private Project project;
    private ResearchAssociate researcher;
    private int hours;

    /**
     * @param project
     * @param researcher
     * @param hours
     */
    public Participation(Project project, ResearchAssociate researcher, int hours) {
        this.project = project;
        this.researcher = researcher;
        this.hours = hours;
        researcher.addParticipation(this);
    }

    public String getParticipationInfo() {
        return "Участие в проекте '" + project.getName() +
                "', исследователь: " + researcher.getName() +
                ", часов: " + hours;
    }
}