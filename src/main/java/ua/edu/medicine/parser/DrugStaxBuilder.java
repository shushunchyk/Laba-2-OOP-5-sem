package ua.edu.medicine.parser;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ua.edu.medicine.model.*;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class DrugStaxBuilder extends AbstractDrugBuilder {
    private static final Logger logger = LogManager.getLogger(DrugStaxBuilder.class);
    private XMLInputFactory inputFactory;

    public DrugStaxBuilder() {
        inputFactory = XMLInputFactory.newInstance();
    }

    @Override
    public void buildListDrugs(String fileName) {
        try (FileInputStream inputStream = new FileInputStream(fileName)) {
            XMLStreamReader reader = inputFactory.createXMLStreamReader(inputStream);
            while (reader.hasNext()) {
                int type = reader.next();
                if (type == XMLStreamConstants.START_ELEMENT) {
                    String name = reader.getLocalName();
                    if (name.equalsIgnoreCase(DrugXmlTag.DRUG.name())) {
                        Drug drug = buildDrug(reader);
                        drugs.add(drug);
                    }
                }
            }
            logger.info("StAX parsing completed. Found " + drugs.size() + " drugs.");
        } catch (XMLStreamException | IOException e) {
            logger.error("StAX parsing error: " + e.getMessage());
        }
    }

    private Drug buildDrug(XMLStreamReader reader) throws XMLStreamException {
        Drug drug = new Drug();
        drug.setId(reader.getAttributeValue(null, "id"));
        
        while (reader.hasNext()) {
            int type = reader.next();
            switch (type) {
                case XMLStreamConstants.START_ELEMENT -> {
                    String name = reader.getLocalName();
                    switch (DrugXmlTag.fromValue(name)) {
                        case NAME -> drug.setName(getText(reader));
                        case PHARM -> drug.setPharm(getText(reader));
                        case GROUP -> drug.setGroup(getText(reader));
                        case ANALOG -> drug.addAnalog(getText(reader));
                        case VERSION -> drug.addVersion(buildVersion(reader));
                    }
                }
                case XMLStreamConstants.END_ELEMENT -> {
                    String name = reader.getLocalName();
                    if (name.equalsIgnoreCase(DrugXmlTag.DRUG.name())) {
                        return drug;
                    }
                }
            }
        }
        return drug;
    }

    private Version buildVersion(XMLStreamReader reader) throws XMLStreamException {
        Version version = new Version();
        version.setType(reader.getAttributeValue(null, "type"));
        
        while (reader.hasNext()) {
            int type = reader.next();
            switch (type) {
                case XMLStreamConstants.START_ELEMENT -> {
                    if (reader.getLocalName().equalsIgnoreCase(DrugXmlTag.MANUFACTURER.name())) {
                        version.addManufacturer(buildManufacturer(reader));
                    }
                }
                case XMLStreamConstants.END_ELEMENT -> {
                    if (reader.getLocalName().equalsIgnoreCase(DrugXmlTag.VERSION.name())) {
                        return version;
                    }
                }
            }
        }
        return version;
    }

    private Manufacturer buildManufacturer(XMLStreamReader reader) throws XMLStreamException {
        Manufacturer mfg = new Manufacturer();
        
        while (reader.hasNext()) {
            int type = reader.next();
            switch (type) {
                case XMLStreamConstants.START_ELEMENT -> {
                    String name = reader.getLocalName();
                    switch (DrugXmlTag.fromValue(name)) {
                        case CERTIFICATE -> {
                            Certificate cert = new Certificate();
                            cert.setNumber(reader.getAttributeValue(null, "number"));
                            cert.setIssueDate(LocalDate.parse(reader.getAttributeValue(null, "issueDate")));
                            cert.setExpDate(LocalDate.parse(reader.getAttributeValue(null, "expDate")));
                            cert.setOrg(reader.getAttributeValue(null, "org"));
                            mfg.setCertificate(cert);
                        }
                        case PACKAGE -> {
                            PackageInfo pkg = new PackageInfo();
                            pkg.setType(reader.getAttributeValue(null, "type"));
                            pkg.setQuantity(Integer.parseInt(reader.getAttributeValue(null, "quantity")));
                            pkg.setPrice(new BigDecimal(reader.getAttributeValue(null, "price")));
                            mfg.setPackageInfo(pkg);
                        }
                        case DOSAGE -> {
                            Dosage dos = new Dosage();
                            dos.setDose(new BigDecimal(reader.getAttributeValue(null, "dose")));
                            dos.setUnit(reader.getAttributeValue(null, "unit"));
                            dos.setFrequency(reader.getAttributeValue(null, "frequency"));
                            mfg.setDosage(dos);
                        }
                    }
                }
                case XMLStreamConstants.END_ELEMENT -> {
                    if (reader.getLocalName().equalsIgnoreCase(DrugXmlTag.MANUFACTURER.name())) {
                        return mfg;
                    }
                }
            }
        }
        return mfg;
    }

    private String getText(XMLStreamReader reader) throws XMLStreamException {
        String text = null;
        if (reader.hasNext()) {
            reader.next();
            text = reader.getText();
        }
        return text != null ? text.trim() : "";
    }
}
