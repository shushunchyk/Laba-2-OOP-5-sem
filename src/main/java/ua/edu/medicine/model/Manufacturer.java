package ua.edu.medicine.model;

public class Manufacturer {
    private Certificate certificate;
    private PackageInfo packageInfo;
    private Dosage dosage;

    public Certificate getCertificate() { return certificate; }
    public void setCertificate(Certificate certificate) { this.certificate = certificate; }
    public PackageInfo getPackageInfo() { return packageInfo; }
    public void setPackageInfo(PackageInfo packageInfo) { this.packageInfo = packageInfo; }
    public Dosage getDosage() { return dosage; }
    public void setDosage(Dosage dosage) { this.dosage = dosage; }
}
