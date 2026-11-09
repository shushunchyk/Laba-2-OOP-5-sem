package ua.edu.medicine.model;

import java.util.ArrayList;
import java.util.List;

public class Version {
    private String type;
    private List<Manufacturer> manufacturers = new ArrayList<>();

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public List<Manufacturer> getManufacturers() { return manufacturers; }
    public void addManufacturer(Manufacturer manufacturer) { this.manufacturers.add(manufacturer); }
}
