package vsu.csf.dorofeyeva_s_v.model;

import java.util.ArrayList;
import java.util.List;

public class Institute {
    private String name;
    private String address;
    private List<ResearchAssociate> researchers;

    /**
     * @param name
     * @param address
     */
    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
        this.researchers = new ArrayList<>();
    }

    public void addResearcher(ResearchAssociate researcher) {
        researchers.add(researcher);
    }

    public String getInstituteInfo() {
        return "Кафедра: " + name + ", адрес: " + address +
                ", исследователей: " + researchers.size();
    }

    public String getName() {
        return name;
    }
}