package ua.edu.medicine.util;

import org.junit.jupiter.api.Test;
import ua.edu.medicine.model.Drug;

import java.io.File;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UtilTest {
    private final String xmlPath = "src/main/resources/data/medicine.xml";
    private final String xsdPath = "src/main/resources/data/medicine.xsd";
    private final String xslPath = "src/main/resources/data/transform.xsl";
    private final String outputXmlPath = "target/grouped_medicine_test.xml"; // Пишемо в target під час тестів

    @Test
    void testXMLValidation() {
        assertTrue(XMLUtils.validateXML(xmlPath, xsdPath), "XML має бути валідним згідно XSD");
    }

    @Test
    void testXMLValidationFailure() {
        // Перевірка на неіснуючий файл
        assertFalse(XMLUtils.validateXML("invalid.xml", xsdPath), "Валідація неіснуючого файлу має повернути false");
    }

    @Test
    void testXSLTTransformation() {
        // Виконуємо трансформацію
        XMLUtils.transformXML(xmlPath, xslPath, outputXmlPath);

        // Перевіряємо, чи файл створився
        File outputFile = new File(outputXmlPath);
        assertTrue(outputFile.exists(), "Вихідний XML-файл після XSLT трансформації має існувати");
        assertTrue(outputFile.length() > 0, "Вихідний файл не має бути порожнім");

        // Прибираємо за собою
        outputFile.delete();
    }

    @Test
    void testDrugComparators() {
        Drug d1 = new Drug();
        d1.setName("Paracetamol");
        d1.setPharm("Darnitsa");

        Drug d2 = new Drug();
        d2.setName("Amoxicillin");
        d2.setPharm("Kyivmed");

        List<Drug> drugs = Arrays.asList(d1, d2);

        // Сортуємо за назвою
        drugs.sort(DrugComparator.BY_NAME);
        assertEquals("Amoxicillin", drugs.get(0).getName());
        assertEquals("Paracetamol", drugs.get(1).getName());

        // Сортуємо за фірмою-виробником
        drugs.sort(DrugComparator.BY_PHARM);
        assertEquals("Darnitsa", drugs.get(0).getPharm());
        assertEquals("Kyivmed", drugs.get(1).getPharm());
    }
}
