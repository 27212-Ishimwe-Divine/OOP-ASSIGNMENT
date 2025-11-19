package qn3;

import java.time.LocalDateTime;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
            String authorityName, String region, String email,
            String categoryName, double rate, String code) {
        super(id, createdDate, updatedDate, authorityName, region, email);
        setCategoryName(categoryName);
        setRate(rate);
        setCode(code);
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        if (categoryName.isBlank())
            throw new IllegalArgumentException("Category required");
        this.categoryName = categoryName;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        if (rate <= 0)
            throw new IllegalArgumentException("Rate must be > 0");
        this.rate = rate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code.length() < 3)
            throw new IllegalArgumentException("Code must be >= 3 chars");
        this.code = code;
    }

}
