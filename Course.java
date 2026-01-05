package com.learnJDBC;

public class Course {
    private int courseId;
    private String courseName;
    private String department;

    public Course(int courseId, String courseName, String department) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.department = department;
    }

    public int getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public String getDepartment() { return department; }
}
