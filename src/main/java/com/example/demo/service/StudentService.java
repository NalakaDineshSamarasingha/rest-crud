package com.example.demo.service;

import com.example.demo.entity.Student;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.StudentRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public Page<Student> findAll(Pageable pa) {
        return repository.findAll(pa);
    }

    public Student getById(Long id) {
        return repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User with id " + id + " Not found"));
    }

    public Student update(Long id, Student student) {
        student.setId(id);
        return repository.save(student);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
