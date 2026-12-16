package com.algorithmssolutions.sms;

import java.util.List;

/** Contract for student record operations. */
public interface StudentOperations {
    void addStudent(Student student);
    Student findStudent(String id);
    boolean updateStudent(String id, String name, String email, String course);
    boolean deleteStudent(String id);
    List<Student> getAllStudents();
}
