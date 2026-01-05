package com.learnJDBC;

public class Student {
    private int studentId;
    private String name;
    private String dob;
    private String department;
    private String email;

    public Student(int studentId, String name, String dob, String department, String email) {
        this.studentId = studentId;
        this.name = name;
        this.dob = dob;
        this.department = department;
        this.email = email;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getDob() { return dob; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
}
