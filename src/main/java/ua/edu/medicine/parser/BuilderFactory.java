package ua.edu.medicine.parser;

public class BuilderFactory {
    public static AbstractDrugBuilder createDrugBuilder(String typeParser) {
        return switch (typeParser.toUpperCase()) {
            case "DOM" -> new DrugDomBuilder();
            // case "SAX" -> new DrugSaxBuilder();
            // case "STAX" -> new DrugStaxBuilder();
            default -> throw new IllegalArgumentException("Unknown parser type: " + typeParser);
        };
    }
}
