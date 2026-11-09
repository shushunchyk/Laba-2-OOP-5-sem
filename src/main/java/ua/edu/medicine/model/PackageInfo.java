package ua.edu.medicine.model;
import java.math.BigDecimal;

public class PackageInfo {
    private String type;
    private int quantity;
    private BigDecimal price;

    public void setType(String type) { this.type = type; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
