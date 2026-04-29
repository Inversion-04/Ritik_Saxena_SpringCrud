package com.example.SpringCrud.repository;

import com.example.SpringCrud.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {
    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Student> rowMapper = (rs, rowNum) -> new Student(
            rs.getInt("id"), rs.getString("name"),
            rs.getString("email"), rs.getString("course")
    );

    public int save(Student s) {
        return jdbcTemplate.update(
                "INSERT INTO student (name, email, course) VALUES (?, ?, ?)",
                s.getName(), s.getEmail(), s.getCourse());
    }

    public List<Student> findAll() {
        return jdbcTemplate.query("SELECT * FROM student", rowMapper);
    }

    public Optional<Student> findById(int id) {
        return jdbcTemplate.query("SELECT * FROM student WHERE id=?", rowMapper, id)
                .stream().findFirst();
    }

    public int update(int id, Student s) {
        return jdbcTemplate.update(
                "UPDATE student SET name=?, email=?, course=? WHERE id=?",
                s.getName(), s.getEmail(), s.getCourse(), id);
    }

    public int deleteById(int id) {
        return jdbcTemplate.update("DELETE FROM student WHERE id=?", id);
    }
}