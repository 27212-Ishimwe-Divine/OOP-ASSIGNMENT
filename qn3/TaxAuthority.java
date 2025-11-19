package qn3;

import java.time.LocalDateTime;

public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String authorityName, String region, String email) {
        super(id, createdDate, updatedDate);
        setAuthorityName(authorityName);
        setRegion(region);
        setEmail(email);
    }

    public String getAuthorityName() {
        return authorityName;
    }

    public void setAuthorityName(String authorityName) {
        if (authorityName.isBlank())
            throw new IllegalArgumentException("Authority name required");
        this.authorityName = authorityName;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        if (region.isBlank())
            throw new IllegalArgumentException("Region required");
        this.region = region;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!email.contains("@"))
            throw new IllegalArgumentException("Invalid email");
        this.email = email;
    }
}
