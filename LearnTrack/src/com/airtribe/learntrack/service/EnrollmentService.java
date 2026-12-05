package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Enrollment.STATUS;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    List<Enrollment> enrollments = new ArrayList<>();

    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService,
            CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void enrollStudent(int studentId, int courseId, LocalDate enrollmentDate) {

        Student student = studentService.getStudentById(studentId);
        Course course = courseService.getCourseById(courseId);

        if (!student.isActive()) {
            throw new IllegalArgumentException("Cannot enroll an inactive student.");
        }

        if (!course.isActive()) {
            throw new IllegalArgumentException("Cannot enroll in an inactive course.");
        }

        if (enrollmentDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Enrollment date cannot be in the past.");
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId,
                enrollmentDate,
                STATUS.ACTIVE);

        enrollments.add(enrollment);
        System.out.println("Successfully entrolled " + student.getDisplayName() + " to "
                + courseService.getCourseById(courseId).getCourseName() + " course !!!");
    }

    public Enrollment getEnrollmentById(int id) {
        for (Enrollment e : enrollments) {
            if (e.getId() == id)
                return e;
        }
        throw new EntityNotFoundException("Enrollment not found: " + id);
    }

    public void getEnrollmentsByStudent(int studentId) {
        try {
            studentService.getStudentById(studentId);
            List<Enrollment> result = new ArrayList<>();
            for (Enrollment enrollment : enrollments) {
                if (enrollment.getStudentId() == studentId) {
                    enrollment.display();
                    result.add(enrollment);
                }
            }
            if (result.size() == 0)
                throw new EntityNotFoundException("No Enrollment found for Student ID: " + studentId);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public void updateEnrollmentStatus(int enrollmentId, STATUS status) {
        try {
            Enrollment enrollment = getEnrollmentById(enrollmentId);
            if(enrollment.getStatus()==status)
                System.out.println(studentService.getStudentById(enrollment.getStudentId()).getFirstName() +"'s enrollment is already "+status+" !!!");
            else{
                enrollment.setStatus(status);
                System.out.println(studentService.getStudentById(enrollment.getStudentId()).getFirstName() +"'s enrollment is updated Successfully !!!");
                getEnrollmentById(enrollmentId).display();
            }
        } catch (Exception ex) {
            throw ex;
        }
    }

}
