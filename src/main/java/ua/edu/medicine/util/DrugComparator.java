package ua.edu.medicine.util;
import ua.edu.medicine.model.Drug;
import java.util.Comparator;

public class DrugComparator {
    public static final Comparator<Drug> BY_NAME = Comparator.comparing(Drug::getName);
    public static final Comparator<Drug> BY_PHARM = Comparator.comparing(Drug::getPharm);
}
