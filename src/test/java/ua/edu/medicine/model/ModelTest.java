package ua.edu.medicine.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {
    private Drug drug;

    @BeforeEach
    void setUp() {
        drug = new Drug();
    }

    @Test
    void testDrugProperties() {
        drug.setId("D1");
        drug.setName("Aspirin");
        drug.setPharm("Bayer");
        drug.setGroup("Painkillers");
        drug.addAnalog("Paracetamol");

        assertEquals("D1", drug.getId());
        assertEquals("Aspirin", drug.getName());
        assertEquals("Bayer", drug.getPharm());
        assertEquals("Painkillers", drug.getGroup());
        assertTrue(drug.getAnalogs().contains("Paracetamol"));
    }

    @Test
    void testDrugVersionAndManufacturer() {
        Version version = new Version();
        version.setType("Tablets");

        Manufacturer mfg = new Manufacturer();

        Certificate cert = new Certificate();
        cert.setNumber("12345");
        cert.setIssueDate(LocalDate.of(2020, 1, 1));

        PackageInfo pkg = new PackageInfo();
        pkg.setPrice(new BigDecimal("50.50"));

        Dosage dosage = new Dosage();
        dosage.setDose(new BigDecimal("500"));

        mfg.setCertificate(cert);
        mfg.setPackageInfo(pkg);
        mfg.setDosage(dosage);

        version.addManufacturer(mfg);
        drug.addVersion(version);

        assertEquals(1, drug.getVersions().size());
        assertEquals("Tablets", drug.getVersions().get(0).getType());
        assertEquals(1, drug.getVersions().get(0).getManufacturers().size());
        assertEquals(new BigDecimal("50.50"), drug.getVersions().get(0).getManufacturers().get(0).getPackageInfo().getPrice());
    }
}
