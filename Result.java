package com.learnJDBC;

public class Result {
    private int resultId;
    private int studentId;
    private int examId;
    private int marks;

    public Result(int resultId, int studentId, int examId, int marks) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.examId = examId;
        this.marks = marks;
    }

    public int getResultId() { return resultId; }
    public int getStudentId() { return studentId; }
    public int getExamId() { return examId; }
    public int getMarks() { return marks; }
}
