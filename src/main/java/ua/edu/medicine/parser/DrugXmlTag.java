package ua.edu.medicine.parser;

public enum DrugXmlTag {
    MEDICINE, DRUG, NAME, PHARM, GROUP, ANALOGS, ANALOG, 
    VERSIONS, VERSION, MANUFACTURER, CERTIFICATE, PACKAGE, DOSAGE;

    public static DrugXmlTag fromValue(String value) {
        return valueOf(value.toUpperCase());
    }
}
