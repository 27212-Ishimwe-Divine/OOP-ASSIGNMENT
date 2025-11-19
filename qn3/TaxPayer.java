package qn3;

import java.time.LocalDateTime;

public class TaxPayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    public TaxPayer(int id, LocalDateTime createdDate, LocalDateTime updatedDate, String authorityName, String region,
            String email, String categoryName, double rate, String code, String tin, String taxpayerName,
            String address) {
        super(id, createdDate, updatedDate, authorityName, region, email, categoryName, rate, code);
    }

    public String getTin() {
        return tin;
    }

    public void setTin(String tin) {
        if (tin.length() != 9 || !tin.matches("\\d{9}"))
            throw new IllegalArgumentException("TIN must be 9 digits");
        this.tin = tin;
    }

    public String getTaxpayerName() {
        return taxpayerName;
    }

    public void setTaxpayerName(String taxpayerName) {
        if (taxpayerName.isBlank())
            throw new IllegalArgumentException("Taxpayer name required");
        this.taxpayerName = taxpayerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address.isBlank())
            throw new IllegalArgumentException("Address required");
        this.address = address;
    }

}
