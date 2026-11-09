package ua.edu.medicine.parser;

import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import ua.edu.medicine.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DrugHandler extends DefaultHandler {
    private List<Drug> drugs;
    private Drug currentDrug;
    private Version currentVersion;
    private Manufacturer currentManufacturer;
    private DrugXmlTag currentEnum;
    private StringBuilder textContent;

    public DrugHandler() {
        this.drugs = new ArrayList<>();
    }

    public List<Drug> getDrugs() {
        return drugs;
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attrs) {
        textContent = new StringBuilder();
        if (qName.equalsIgnoreCase("Medicine") || qName.equalsIgnoreCase("Analogs") || qName.equalsIgnoreCase("Versions")) {
            return;
        }
        
        DrugXmlTag tag = DrugXmlTag.fromValue(qName);
        switch (tag) {
            case DRUG -> {
                currentDrug = new Drug();
                currentDrug.setId(attrs.getValue("id"));
            }
            case VERSION -> {
                currentVersion = new Version();
                currentVersion.setType(attrs.getValue("type"));
            }
            case MANUFACTURER -> currentManufacturer = new Manufacturer();
            case CERTIFICATE -> {
                Certificate cert = new Certificate();
                cert.setNumber(attrs.getValue("number"));
                cert.setIssueDate(LocalDate.parse(attrs.getValue("issueDate")));
                cert.setExpDate(LocalDate.parse(attrs.getValue("expDate")));
                cert.setOrg(attrs.getValue("org"));
                currentManufacturer.setCertificate(cert);
            }
            case PACKAGE -> {
                PackageInfo pkg = new PackageInfo();
                pkg.setType(attrs.getValue("type"));
                pkg.setQuantity(Integer.parseInt(attrs.getValue("quantity")));
                pkg.setPrice(new BigDecimal(attrs.getValue("price")));
                currentManufacturer.setPackageInfo(pkg);
            }
            case DOSAGE -> {
                Dosage dos = new Dosage();
                dos.setDose(new BigDecimal(attrs.getValue("dose")));
                dos.setUnit(attrs.getValue("unit"));
                dos.setFrequency(attrs.getValue("frequency"));
                currentManufacturer.setDosage(dos);
            }
            default -> currentEnum = tag;
        }
    }

    @Override
    public void characters(char[] ch, int start, int length) {
        if (textContent != null) {
            textContent.append(ch, start, length);
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) {
        DrugXmlTag tag = DrugXmlTag.fromValue(qName);
        switch (tag) {
            case DRUG -> drugs.add(currentDrug);
            case VERSION -> currentDrug.addVersion(currentVersion);
            case MANUFACTURER -> currentVersion.addManufacturer(currentManufacturer);
            case NAME -> currentDrug.setName(textContent.toString().trim());
            case PHARM -> currentDrug.setPharm(textContent.toString().trim());
            case GROUP -> currentDrug.setGroup(textContent.toString().trim());
            case ANALOG -> currentDrug.addAnalog(textContent.toString().trim());
        }
        currentEnum = null;
    }
}
