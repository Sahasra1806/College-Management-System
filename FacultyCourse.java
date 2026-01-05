package com.learnJDBC;

public class FacultyCourse {
    private int facultyCourseId;
    private int facultyId;
    private int courseId;

    public FacultyCourse(int facultyCourseId, int facultyId, int courseId) {
        this.facultyCourseId = facultyCourseId;
        this.facultyId = facultyId;
        this.courseId = courseId;
    }

    public int getFacultyCourseId() { return facultyCourseId; }
    public int getFacultyId() { return facultyId; }
    public int getCourseId() { return courseId; }
}
