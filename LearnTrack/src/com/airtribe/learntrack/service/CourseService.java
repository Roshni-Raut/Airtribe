package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public void addCourse(String name, String description, int durationInWeeks) {

        if (durationInWeeks <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero.");
        }

        Course course = new Course(
                IdGenerator.getNextCourseId(),
                name,
                description,
                durationInWeeks,
                true);

        courses.add(course);
    }

    public List<Course> listCourses() {
        return courses;
    }

    public Course getCourseById(int id) {
        for(Course c : courses){
            if(c.getId()==id){
                return c;
            }
        }

        throw new EntityNotFoundException("Course not found with ID: " + id);
    }

    public void updateCourse(int id, String name, String description, int duration) {
        Course course = getCourseById(id);

        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero.");
        }
        Course newCourse = new Course(id, name, description, duration, course.isActive());
        courses.remove(course);
        courses.add(newCourse);
    }

    public void deactivateCourse(int id) {
        Course course = getCourseById(id);
        if (course.isActive()) {
            course.setActive(false);
            display(id);
            System.out.println("Course: " + course.getCourseName() + " is deactivated !!!");
        } else {
            System.out.println("Course: " + course.getCourseName() + " is already deactivated !!!");
        }
    }

    public void activateCourse(int id) {
        Course course = getCourseById(id);
        if (!course.isActive()) {
            course.setActive(true);
            display(id);
            System.out.println("Course: " + course.getCourseName() + " is reactivated !!!");
        } else {
            System.out.println("Course: " + course.getCourseName() + " is already activated !!!");
        }
    }

    public void displayAll() {
        if (courses.isEmpty()) {
            System.out.println("No Course found!!!");
            return;
        }
        for (Course c : courses) {
            System.out.println(
                    "ID: " + c.getId() + " | Name: " + c.getCourseName() + " | description: " + c.getDescription()
                            + " | Duration in weeks: " + c.getDurationInWeeks() + " | Active: " + c.isActive());
        }
    }

    public void display(int id) {
        Course c = getCourseById(id);
        System.out.println(
                "ID: " + c.getId() + " | Name: " + c.getCourseName() + " | description: " + c.getDescription()
                        + " | Duration in weeks: " + c.getDurationInWeeks() + " | Active: " + c.isActive());
    }

}