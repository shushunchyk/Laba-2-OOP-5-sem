package ua.knu.xmlparser;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Medicine {
    private String id;
    private String name;
    private String pharm;
    private String group;
    private List<String> analogs = new ArrayList<>();

    // TODO: Додати гетери та сетери

    @Override
    public String toString() {
        return ""; // TODO: Реалізувати виведення
    }
}

class MedicineNameComparator implements Comparator<Medicine> {
    @Override
    public int compare(Medicine m1, Medicine m2) {
        return 0; // TODO: Реалізувати логіку порівняння
    }
}
