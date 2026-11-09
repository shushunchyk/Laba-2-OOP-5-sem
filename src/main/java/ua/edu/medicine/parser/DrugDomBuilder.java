package ua.edu.medicine.parser;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.*;
import ua.edu.medicine.model.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.math.BigDecimal;
import java.time.LocalDate;

public class DrugDomBuilder extends AbstractDrugBuilder {
    private static final Logger logger = LogManager.getLogger(DrugDomBuilder.class);
    private DocumentBuilder docBuilder;

    public DrugDomBuilder() {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            docBuilder = factory.newDocumentBuilder();
        } catch (Exception e) {
            logger.error("Error configuring DOM parser: " + e.getMessage());
        }
    }

    @Override
    public void buildListDrugs(String fileName) {
        try {
            Document doc = docBuilder.parse(fileName);
            Element root = doc.getDocumentElement();
            NodeList drugList = root.getElementsByTagName("Drug");
            
            for (int i = 0; i < drugList.getLength(); i++) {
                Element drugElement = (Element) drugList.item(i);
                Drug drug = buildDrug(drugElement);
                drugs.add(drug);
            }
            logger.info("DOM parsing completed. Found " + drugs.size() + " drugs.");
        } catch (Exception e) {
            logger.error("DOM parsing error: " + e.getMessage());
        }
    }

    private Drug buildDrug(Element drugElement) {
        Drug drug = new Drug();
        drug.setId(drugElement.getAttribute("id"));
        drug.setName(getElementTextContent(drugElement, "Name"));
        drug.setPharm(getElementTextContent(drugElement, "Pharm"));
        drug.setGroup(getElementTextContent(drugElement, "Group"));

        // Versions
        NodeList versionList = drugElement.getElementsByTagName("Version");
        for (int i = 0; i < versionList.getLength(); i++) {
            Element versionElement = (Element) versionList.item(i);
            Version version = new Version();
            version.setType(versionElement.getAttribute("type"));

            NodeList mfgList = versionElement.getElementsByTagName("Manufacturer");
            for (int j = 0; j < mfgList.getLength(); j++) {
                Element mfgElement = (Element) mfgList.item(j);
                Manufacturer mfg = new Manufacturer();
                
                // Certificate
                Element certEl = (Element) mfgElement.getElementsByTagName("Certificate").item(0);
                Certificate cert = new Certificate();
                cert.setNumber(certEl.getAttribute("number"));
                cert.setIssueDate(LocalDate.parse(certEl.getAttribute("issueDate")));
                cert.setExpDate(LocalDate.parse(certEl.getAttribute("expDate")));
                cert.setOrg(certEl.getAttribute("org"));
                mfg.setCertificate(cert);

                // Package & Dosage omitted for brevity (same logic)
                version.addManufacturer(mfg);
            }
            drug.addVersion(version);
        }
        return drug;
    }

    private static String getElementTextContent(Element element, String elementName) {
        NodeList nList = element.getElementsByTagName(elementName);
        Node node = nList.item(0);
        return node != null ? node.getTextContent() : "";
    }
}
