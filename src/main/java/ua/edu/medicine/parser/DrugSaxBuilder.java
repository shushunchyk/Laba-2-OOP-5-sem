package ua.edu.medicine.parser;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.IOException;

public class DrugSaxBuilder extends AbstractDrugBuilder {
    private static final Logger logger = LogManager.getLogger(DrugSaxBuilder.class);
    private DrugHandler handler;
    private XMLReader reader;

    public DrugSaxBuilder() {
        handler = new DrugHandler();
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            reader = saxParser.getXMLReader();
            reader.setContentHandler(handler);
        } catch (ParserConfigurationException | SAXException e) {
            logger.error("SAX parser configuration error: " + e.getMessage());
        }
    }

    @Override
    public void buildListDrugs(String fileName) {
        try {
            reader.parse(fileName);
            this.drugs = handler.getDrugs();
            logger.info("SAX parsing completed. Found " + drugs.size() + " drugs.");
        } catch (SAXException | IOException e) {
            logger.error("SAX parsing error: " + e.getMessage());
        }
    }
}
