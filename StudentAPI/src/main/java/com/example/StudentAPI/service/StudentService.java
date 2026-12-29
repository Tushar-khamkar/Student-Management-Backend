
package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Create Student
    public Student addStudent(Student student) {
        student.setId(null);
        return studentRepository.save(student);
    }

    // Read Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Update Student
    public Student updateStudent(int id, Student updatedStudent) {

        if (studentRepository.existsById(id)) {

            updatedStudent.setId(id);

            return studentRepository.save(updatedStudent);
        }

        return null;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        if (studentRepository.existsById(id)) {

            studentRepository.deleteById(id);

            return true;
        }

        return false;
    }
}
