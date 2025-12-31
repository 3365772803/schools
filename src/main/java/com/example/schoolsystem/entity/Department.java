package com.example.schoolsystem.entity;

public class Department {
    private Integer id;
    private String departmentName;
    private String building;
    private String major; // 注意：不是 marjor
    private String dean;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public String getDean() { return dean; }
    public void setDean(String dean) { this.dean = dean; }
}