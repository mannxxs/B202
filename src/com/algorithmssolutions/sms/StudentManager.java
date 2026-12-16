package com.algorithmssolutions.sms;

import java.util.ArrayList;
import java.util.List;

/** In-memory application service. Synchronized methods protect shared state. */
public class StudentManager implements StudentOperations {
    private final List<Student> students = new ArrayList<>();

    @Override
    public synchronized void addStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student is required.");
        if (findStudentInternal(student.getId()) != null) {
            throw new IllegalArgumentException("A student with this ID already exists.");
        }
        students.add(student);
    }

    @Override
    public synchronized Student findStudent(String id) {
        Student found = findStudentInternal(id);
        return found == null ? null : found.copy();
    }

    private Student findStudentInternal(String id) {
        if (id == null) return null;
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id.trim())) return student;
        }
        return null;
    }

    @Override
    public synchronized boolean updateStudent(String id, String name, String email, String course) {
        Student student = findStudentInternal(id);
        if (student == null) return false;
        // Validate all incoming values before changing the record.
        Student validated = new Student(student.getId(), name, email, course);
        student.setName(validated.getName());
        student.setEmail(validated.getEmail());
        student.setCourse(validated.getCourse());
        return true;
    }

    @Override
    public synchronized boolean deleteStudent(String id) {
        Student student = findStudentInternal(id);
        return student != null && students.remove(student);
    }

    @Override
    public synchronized List<Student> getAllStudents() {
        List<Student> copy = new ArrayList<>();
        for (Student student : students) copy.add(student.copy());
        return copy;
    }

    public synchronized boolean addMark(String id, double mark) {
        Student student = findStudentInternal(id);
        if (student == null) return false;
        student.addMark(mark);
        return true;
    }
}
