package com.airtribe.learntrack.entity;

import java.time.LocalDate;

public class Enrollment {
    public enum STATUS {
        ACTIVE, COMPLETED, CANCELLED
    };

    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrollmentDate;
    private STATUS status;

    public Enrollment(int id, int studentId, int courseId, LocalDate enrollmentDate, STATUS status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public STATUS getStatus() {
        return status;
    }

    public void setStatus(STATUS status) {
        this.status = status;
    }

    public void display() {
        System.out.println(
                "ID: " + id + " | Course ID: " + courseId + " | Student ID: " + studentId
                        + " | Enrollment Date: " + enrollmentDate + " | Status: " + status);

    }
}
