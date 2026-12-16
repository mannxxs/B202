package com.algorithmssolutions.sms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A student is a person with a course and zero or more assessment marks. */
public class Student extends Person {
    private String course;
    private final List<Double> marks = new ArrayList<>();

    public Student(String id, String name, String email, String course) {
        super(id, name, email);
        setCourse(course);
    }

    public String getCourse() { return course; }
    public void setCourse(String course) {
        this.course = requireText(course, "Course");
    }

    public void addMark(double mark) {
        if (Double.isNaN(mark) || mark < 0 || mark > 100) {
            throw new IllegalArgumentException("A mark must be between 0 and 100.");
        }
        marks.add(mark);
    }

    public List<Double> getMarks() {
        return Collections.unmodifiableList(new ArrayList<>(marks));
    }

    public double getAverage() {
        if (marks.isEmpty()) return 0.0;
        double total = 0;
        for (double mark : marks) total += mark;
        return total / marks.size();
    }

    public String getGrade() {
        if (marks.isEmpty()) return "Not graded";
        return GradeCalculator.gradeFor(getAverage());
    }

    /** Used when creating a safe snapshot for file operations. */
    public Student copy() {
        Student copy = new Student(getId(), getName(), getEmail(), course);
        for (double mark : marks) copy.addMark(mark);
        return copy;
    }

    @Override
    public String getSummary() {
        return String.format(
            "ID: %s | Name: %s | Email: %s | Course: %s | Average: %.2f | Grade: %s",
            getId(), getName(), getEmail(), course, getAverage(), getGrade()
        );
    }
}
