package com.schoolmanagementsystem.service;

import com.schoolmanagementsystem.entity.Teacher;

import java.util.List;

public interface TeacherService {
    Teacher createTeacher(Teacher teacher);

    void deleteTeacher(int id);

    Teacher updateTeacher(int id, Teacher teacher);

    Teacher getTeacherById(int id);

    List<Teacher> getAllTeachers();
}
