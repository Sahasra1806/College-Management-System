package com.learnJDBC;



public class Exam {
    private int examId;
    private int courseId;
    private String examDate;

    public Exam(int examId, int courseId, String examDate) {
        this.examId = examId;
        this.courseId = courseId;
        this.examDate = examDate;
    }

    public int getExamId() { return examId; }
    public int getCourseId() { return courseId; }
    public String getExamDate() { return examDate; }
}
