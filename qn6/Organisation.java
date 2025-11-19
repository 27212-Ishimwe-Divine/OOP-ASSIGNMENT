package qn6;

import java.time.LocalDateTime;

public class Organisation extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organisation(int id, LocalDateTime createdDate, LocalDateTime updatedDate, String orgName, String orgCode,
            String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (orgName.isBlank())
            throw new IllegalArgumentException("Org name required");
        if (orgCode.length() < 3)
            throw new IllegalArgumentException("Org code >= 3 chars");
        if (!rssbNumber.matches("\\d{8}"))
            throw new IllegalArgumentException("RSSB must be 8 digits");
        if (!contactEmail.contains("@"))
            throw new IllegalArgumentException("Invalid email");

        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() {
        return orgName;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public String getRssbNumber() {
        return rssbNumber;
    }

    public String getContactEmail() {
        return contactEmail;
    }
}
