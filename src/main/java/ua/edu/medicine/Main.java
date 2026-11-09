package ua.edu.medicine;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ua.edu.medicine.util.XMLUtils;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        String xml = "src/main/resources/data/medicine.xml";
        String xsd = "src/main/resources/data/medicine.xsd";
        String xsl = "src/main/resources/data/transform.xsl";
        String outputXml = "src/main/resources/data/grouped_medicine.xml";

        if (XMLUtils.validateXML(xml, xsd)) {
            logger.info("Starting parsers...");
            // Тут ініціалізуєте фабрику: DrugBuilderFactory.createDrugBuilder("SAX/DOM/StAX");
            // builder.buildListDrugs(xml);
            // Сортування: Collections.sort(builder.getDrugs(), DrugComparator.BY_NAME);
            
            XMLUtils.transformXML(xml, xsl, outputXml);
        }
    }
}
