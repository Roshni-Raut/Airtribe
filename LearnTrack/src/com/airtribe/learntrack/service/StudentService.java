package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();

    public Student getStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        throw new EntityNotFoundException("Student not found with ID: " + id);
    }

    public void addStudent(String firstName, String lastName, String batch, String email) {
        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName,
                lastName,
                batch,
                email,
                true);

        students.add(student);
    }

    private void removeStudent(int id) {
        try {
            Student s = getStudentById(id);
            students.remove(s);
        } catch (Exception ex) {
            throw ex;
        }
    }

    public void updateStudent(Student s) {
        try {
            Student old = getStudentById(s.getId());
            removeStudent(s.getId());
            students.add(s); // added updated student
        } catch (Exception ex) {
            throw ex;
        }
    }

    public List<Student> listStudents() {
        if (students.isEmpty())
            System.out.println("No Student registered");
        return new ArrayList<>(students);

    }

    public void deactivateStudent(int id) {
        Student student = getStudentById(id);
        if (student.isActive()) {
            student.setActive(false);
            System.out.println(student.getDisplayName() + " is deactivated !!!");
        } else {
            System.out.println(student.getDisplayName() + " is already deactivated !!!");
        }
    }

    public void reActivateStudent(int id) {
        Student student = getStudentById(id);
        if (!student.isActive()) {
            student.setActive(true);
            System.out.println(student.getDisplayName() + " is reactivated !!!");
        } else {
            System.out.println(student.getDisplayName() + " is already activated !!!");
        }
    }

    public List<Student> getAllStudents(){
        return students;
    }

}
