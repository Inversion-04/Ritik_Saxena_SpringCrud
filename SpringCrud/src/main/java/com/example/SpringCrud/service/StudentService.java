package com.example.SpringCrud.service;

import com.example.SpringCrud.model.Student;
import com.example.SpringCrud.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) { this.repo = repo; }

    public String create(Student s) {
        return repo.save(s) > 0 ? "Student created" : "Failed";
    }
    public List<Student> getAll() { return repo.findAll(); }
    public Optional<Student> getById(int id) { return repo.findById(id); }
    public String update(int id, Student s) {
        return repo.update(id, s) > 0 ? "Student updated" : "Not found";
    }
    public String delete(int id) {
        return repo.deleteById(id) > 0 ? "Student deleted" : "Not found";
    }
}