package qn5;

import java.time.LocalDateTime;

public class Insitution extends Entity {
    private String institutionName;
    private String code;
    private String address;

    public Insitution(int id, LocalDateTime createdDate, LocalDateTime updatedDate, String institutionName, String code,
            String address) {
        super(id, createdDate, updatedDate);
        this.institutionName = institutionName;
        this.code = code;
        this.address = address;

        if (institutionName.isBlank())
            throw new IllegalArgumentException("Name required");
        if (code.length() < 3)
            throw new IllegalArgumentException("Code must have ≥ 3 chars");

        this.institutionName = institutionName;
        this.code = code;
        this.address = address;
    }

    public String getInstitutionName() {
        return institutionName;
    }

    public void setInstitutionName(String institutionName) {
        this.institutionName = institutionName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

}
