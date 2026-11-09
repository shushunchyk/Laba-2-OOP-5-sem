package ua.edu.medicine.model;
import java.math.BigDecimal;

public class Dosage {
    private BigDecimal dose;
    private String unit;
    private String frequency;

    public void setDose(BigDecimal dose) { this.dose = dose; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setFrequency(String frequency) { this.frequency = frequency; }
}
