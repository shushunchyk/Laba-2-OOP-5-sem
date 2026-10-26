package ua.knu.xmlparser;

import java.util.List;

public interface MedicineParser {
    List<Medicine> parse(String filePath);
}
