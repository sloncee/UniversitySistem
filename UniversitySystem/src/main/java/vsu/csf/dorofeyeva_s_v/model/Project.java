package vsu.csf.dorofeyeva_s_v.model;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Проект
 */
public class Project {
    private String name;
    private Date start;
    private Date end;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd.MM.yyyy");

    /**
     * @param name
     * @param start
     * @param end
     */
    public Project(String name, Date start, Date end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getProjectInfo() {
        return "Проект: " + name + ", период: " +
                DATE_FORMAT.format(start) + " - " +
                DATE_FORMAT.format(end);
    }

    public String getName() {
        return name;
    }
}