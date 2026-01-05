package com.learnJDBC;

public class Faculty {
    private int facultyId;
    private String name;
    private String department;
    private String email;

    public Faculty(int facultyId, String name, String department, String email) {
        this.facultyId = facultyId;
        this.name = name;
        this.department = department;
        this.email = email;
    }

    public int getFacultyId() { return facultyId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
}
