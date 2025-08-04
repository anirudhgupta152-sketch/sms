package com.schoolmanagementsystem.service;

import com.schoolmanagementsystem.entity.Student;

import java.util.List;

public interface StudentService {
    public Student createStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(int id);

    Student updateStudent(int id, Student updatedStudent);

    void deleteStudent(int id);
}
