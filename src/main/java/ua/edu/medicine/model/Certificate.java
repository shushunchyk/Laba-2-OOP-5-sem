package ua.edu.medicine.model;
import java.time.LocalDate;

public class Certificate {
    private String number;
    private LocalDate issueDate;
    private LocalDate expDate;
    private String org;

    public void setNumber(String number) { this.number = number; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }
    public void setExpDate(LocalDate expDate) { this.expDate = expDate; }
    public void setOrg(String org) { this.org = org; }
}
