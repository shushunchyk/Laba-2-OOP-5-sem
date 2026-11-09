package ua.edu.medicine.model;

import java.util.ArrayList;
import java.util.List;

public class Drug {
    private String id;
    private String name;
    private String pharm;
    private String group;
    private List<String> analogs = new ArrayList<>();
    private List<Version> versions = new ArrayList<>();

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPharm() { return pharm; }
    public void setPharm(String pharm) { this.pharm = pharm; }
    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }
    public List<String> getAnalogs() { return analogs; }
    public void addAnalog(String analog) { this.analogs.add(analog); }
    public List<Version> getVersions() { return versions; }
    public void addVersion(Version version) { this.versions.add(version); }

    @Override
    public String toString() {
        return "Drug{" + "id='" + id + '\'' + ", name='" + name + '\'' + 
               ", pharm='" + pharm + '\'' + ", group='" + group + '\'' + '}';
    }
}
