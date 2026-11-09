package ua.edu.medicine.parser;

import ua.edu.medicine.model.Drug;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractDrugBuilder {
    protected List<Drug> drugs;
    public AbstractDrugBuilder() { this.drugs = new ArrayList<>(); }
    public List<Drug> getDrugs() { return drugs; }
    public abstract void buildListDrugs(String fileName);
}
