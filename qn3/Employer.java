package qn3;

import java.time.LocalDateTime;

public class Employer extends TaxPayer {
    private String employerName;
    private String employerTIN;
    private String contact;

    public Employer(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String authorityName, String region, String email,
            String categoryName, double rate, String code,
            String tin, String taxpayerName, String address,
            String employerName, String employerTIN, String contact) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code,
                tin, taxpayerName, address);
        setEmployerName(employerName);
        setEmployerTIN(employerTIN);
        setContact(contact);
    }

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(String employerName) {
        if (employerName.isBlank())
            throw new IllegalArgumentException("Employer name required");
        this.employerName = employerName;
    }

    public String getEmployerTIN() {
        return employerTIN;
    }

    public void setEmployerTIN(String employerTIN) {
        if (employerTIN.length() != 9 || !employerTIN.matches("\\d{9}"))
            throw new IllegalArgumentException("Employer TIN must be 9 digits");
        this.employerTIN = employerTIN;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (contact.length() != 10 || !contact.matches("\\d{10}"))
            throw new IllegalArgumentException("Contact must be 10 digits");
        this.contact = contact;
    }
}
