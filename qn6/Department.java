package qn6;

import java.time.LocalDateTime;

public class Department extends Organisation {

    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, LocalDateTime created, LocalDateTime updated,
            String orgName, String orgCode, String rssbNumber, String contactEmail,
            String deptName, String deptCode, String managerName) {
        super(id, created, updated, orgName, orgCode, rssbNumber, contactEmail);

        if (deptName.isBlank() || managerName.isBlank())
            throw new IllegalArgumentException("Dept name and manager required");
        if (deptCode.length() < 3)
            throw new IllegalArgumentException("Dept code >= 3 chars");

        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public String getManagerName() {
        return managerName;
    }
}
