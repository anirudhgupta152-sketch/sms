package com.schoolmanagementsystem.service.serviceImpl;

import com.schoolmanagementsystem.entity.Student;
import com.schoolmanagementsystem.entity.Teacher;
import com.schoolmanagementsystem.repository.StudentRepository;
import com.schoolmanagementsystem.repository.TeacherRepository;
import com.schoolmanagementsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public Student createStudent(Student student) {

        Integer employeeId = student.getTeacher().getEmployeeId();
        // Check if teacher is provided and employeeId is not null
        if (student.getTeacher() != null && employeeId != null) {
            Integer teacherId = student.getTeacher().getEmployeeId();
            Teacher teacher = teacherRepository.findById(teacherId)
                    .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + teacherId));
            student.setTeacher(teacher);
        } else {
            student.setTeacher(null); // Optional: explicitly set null if teacher info is missing
        }

        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(int id, Student updatedStudent) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        existing.setStandard(updatedStudent.getStandard());
        existing.setSection(updatedStudent.getSection());
        existing.setName(updatedStudent.getName());

        if (updatedStudent.getTeacher() != null && updatedStudent.getTeacher().getEmployeeId() != null) {
            Integer teacherId = updatedStudent.getTeacher().getEmployeeId();
            Teacher teacher = teacherRepository.findById(teacherId)
                    .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + teacherId));
            existing.setTeacher(teacher);
        } else {
            existing.setTeacher(null); // Optional: remove existing teacher if not provided
        }

        return studentRepository.save(existing);
    }


    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }


    @Override
    public void deleteStudent(int id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }
}
