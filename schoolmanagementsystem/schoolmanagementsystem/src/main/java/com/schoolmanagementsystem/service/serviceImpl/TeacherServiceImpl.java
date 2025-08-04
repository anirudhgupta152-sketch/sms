package com.schoolmanagementsystem.service.serviceImpl;

import com.schoolmanagementsystem.entity.Teacher;
import com.schoolmanagementsystem.repository.TeacherRepository;
import com.schoolmanagementsystem.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public Teacher createTeacher(Teacher teacher) {
        // Ensures students (if included) are linked to this teacher
        if (teacher.getStudents() != null) {
            teacher.getStudents().forEach(student -> student.setTeacher(teacher));
        }
        return teacherRepository.save(teacher);
    }

    @Override
    public void deleteTeacher(int id) {
        if (!teacherRepository.existsById(id)) {
            throw new RuntimeException("Teacher not found with id: " + id);
        }
        teacherRepository.deleteById(id);
    }

    @Override
    public Teacher updateTeacher(int id, Teacher updatedTeacher) {
        Optional<Teacher> existingOptional = teacherRepository.findById(id);
        if (existingOptional.isEmpty()) {
            throw new RuntimeException("Teacher not found with id: " + id);
        }

        Teacher existingTeacher = existingOptional.get();
        existingTeacher.setName(updatedTeacher.getName());
        existingTeacher.setSubject(updatedTeacher.getSubject());
        existingTeacher.setExperience(updatedTeacher.getExperience());

        // If updating students list in future:
        // if (updatedTeacher.getStudents() != null) {
        //     updatedTeacher.getStudents().forEach(student -> student.setTeacher(existingTeacher));
        //     existingTeacher.setStudents(updatedTeacher.getStudents());
        // }

        return teacherRepository.save(existingTeacher);
    }

    @Override
    public Teacher getTeacherById(int id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }
}
