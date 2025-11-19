package qn1;

import java.time.LocalDate;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
            String contactNumber, String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        if (categoryName == null || categoryName.isEmpty())
            throw new IllegalArgumentException("Category name required");

        if (categoryCode == null || categoryCode.length() < 3 || !categoryCode.matches("[a-zA-Z0-9]+"))
            throw new IllegalArgumentException("Invalid category code");

        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

}
