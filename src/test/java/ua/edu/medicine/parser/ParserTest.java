package ua.edu.medicine.parser;

import org.junit.jupiter.api.Test;
import ua.edu.medicine.model.Drug;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParserTest {
    // Використовуємо реальний XML з проєкту для тестів
    private final String xmlPath = "src/main/resources/data/medicine.xml";

    @Test
    void testBuilderFactory() {
        assertTrue(BuilderFactory.createDrugBuilder("DOM") instanceof DrugDomBuilder);
        assertTrue(BuilderFactory.createDrugBuilder("SAX") instanceof DrugSaxBuilder);
        assertTrue(BuilderFactory.createDrugBuilder("STAX") instanceof DrugStaxBuilder);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            BuilderFactory.createDrugBuilder("UNKNOWN");
        });
        assertTrue(exception.getMessage().contains("Unknown parser type"));
    }

    @Test
    void testDomParser() {
        AbstractDrugBuilder builder = BuilderFactory.createDrugBuilder("DOM");
        builder.buildListDrugs(xmlPath);
        validateParsedData(builder.getDrugs());
    }

    @Test
    void testSaxParser() {
        AbstractDrugBuilder builder = BuilderFactory.createDrugBuilder("SAX");
        builder.buildListDrugs(xmlPath);
        validateParsedData(builder.getDrugs());
    }

    @Test
    void testStaxParser() {
        AbstractDrugBuilder builder = BuilderFactory.createDrugBuilder("STAX");
        builder.buildListDrugs(xmlPath);
        validateParsedData(builder.getDrugs());
    }

    @Test
    void testDrugXmlTagEnum() {
        assertEquals(DrugXmlTag.DRUG, DrugXmlTag.fromValue("Drug"));
        assertEquals(DrugXmlTag.MEDICINE, DrugXmlTag.fromValue("MEDICINE"));
        assertThrows(IllegalArgumentException.class, () -> DrugXmlTag.fromValue("InvalidTag"));
    }

    // Загальний метод для перевірки результатів парсингу
    private void validateParsedData(List<Drug> drugs) {
        assertNotNull(drugs);
        assertFalse(drugs.isEmpty(), "Список препаратів не повинен бути порожнім");
        assertTrue(drugs.size() >= 2, "В XML має бути хоча б 2 препарати");

        Drug firstDrug = drugs.stream().filter(d -> d.getId().equals("D1")).findFirst().orElse(null);
        assertNotNull(firstDrug);
        assertEquals("Paracetamol", firstDrug.getName());
        assertEquals("Painkillers", firstDrug.getGroup());
        assertFalse(firstDrug.getVersions().isEmpty());
    }
}
