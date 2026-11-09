package ua.edu.medicine.util;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import javax.xml.XMLConstants;
import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.*;
import java.io.File;

public class XMLUtils {
    private static final Logger logger = LogManager.getLogger(XMLUtils.class);

    public static boolean validateXML(String xml, String xsd) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = factory.newSchema(new File(xsd));
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new File(xml)));
            logger.info("XML is valid.");
            return true;
        } catch (Exception e) {
            logger.error("XML Validation failed: " + e.getMessage());
            return false;
        }
    }

    public static void transformXML(String xml, String xsl, String output) {
        try {
            TransformerFactory factory = TransformerFactory.newInstance();
            Transformer transformer = factory.newTransformer(new StreamSource(new File(xsl)));
            transformer.transform(new StreamSource(new File(xml)), new StreamResult(new File(output)));
            logger.info("XSLT transformation complete.");
        } catch (TransformerException e) {
            logger.error("Transformation error: " + e.getMessage());
        }
    }
}
