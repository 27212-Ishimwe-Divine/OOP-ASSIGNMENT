package qn5;

import java.time.LocalDateTime;

public class Department extends Insitution {
    private String departmentName;
    private String departmentHead;

    public Department(int id, LocalDateTime created, LocalDateTime updated,
            String instName, String code, String address,
            String departmentName, String departmentHead) {

        super(id, created, updated, instName, code, address);

        if (departmentName.isBlank() || departmentHead.isBlank())
            throw new IllegalArgumentException("Department fields required");

        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(String departmentHead) {
        this.departmentHead = departmentHead;
    }

}
