package ua.edu.medicine;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ua.edu.medicine.model.Drug;
import ua.edu.medicine.parser.AbstractDrugBuilder;
import ua.edu.medicine.parser.BuilderFactory;
import ua.edu.medicine.util.DrugComparator;
import ua.edu.medicine.util.XMLUtils;

import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        String xmlPath = "src/main/resources/data/medicine.xml";
        String xsdPath = "src/main/resources/data/medicine.xsd";
        String xslPath = "src/main/resources/data/transform.xsl";
        String outputXmlPath = "src/main/resources/data/grouped_medicine.xml";

        logger.info("=== ЕТАП 1: Валідація XML ===");
        if (XMLUtils.validateXML(xmlPath, xsdPath)) {
            logger.info("XML документ є валідним.\n");

            logger.info("=== ЕТАП 2: Парсинг та Сортування ===");
            // Перевіряємо роботу всіх трьох парсерів
            String[] parserTypes = {"DOM", "SAX", "STAX"};

            for (String type : parserTypes) {
                logger.info("--- Ініціалізація {} парсера ---", type);
                
                // Використання патерну Factory
                AbstractDrugBuilder builder = BuilderFactory.createDrugBuilder(type);
                builder.buildListDrugs(xmlPath);
                
                List<Drug> drugs = builder.getDrugs();
                logger.info("Успішно зчитано {} препаратів.", drugs.size());

                // Сортування об'єктів за допомогою Comparator (за назвою)
                drugs.sort(DrugComparator.BY_NAME);
                
                logger.info("Результат після сортування за назвою:");
                for (Drug drug : drugs) {
                    logger.info(" - [ID: {}] {} (Виробник: {}, Група: {})", 
                            drug.getId(), drug.getName(), drug.getPharm(), drug.getGroup());
                }
                logger.info("--------------------------------\n");
            }

            logger.info("=== ЕТАП 3: XSLT Трансформація ===");
            XMLUtils.transformXML(xmlPath, xslPath, outputXmlPath);
            logger.info("Трансформація завершена. Результат збережено у: {}", outputXmlPath);

        } else {
            logger.error("XML не пройшов валідацію за XSD схемою. Виконання програми зупинено.");
        }
    }
}
