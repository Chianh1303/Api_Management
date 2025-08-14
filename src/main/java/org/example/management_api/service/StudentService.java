package org.example.management_api.service;


import org.example.management_api.model.Student;
import org.example.management_api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student student) {
        Optional<Student> existing = studentRepository.findById(id);
        if (existing.isPresent()) {
            student.setStudentId(id);
            return studentRepository.save(student);
        }
        return null;
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Student> searchByName(String keyword) {
        return studentRepository.findByFirstNameAndLastName(keyword, keyword);
    }

    public List<Student> searchByClassName(String className) {
        return studentRepository.findByClassName(className);
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
