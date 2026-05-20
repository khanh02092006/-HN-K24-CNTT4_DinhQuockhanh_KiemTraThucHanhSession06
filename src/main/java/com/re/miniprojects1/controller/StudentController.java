package com.re.miniprojects1.controller;

import com.re.miniprojects1.entity.Student;
import com.re.miniprojects1.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;


    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }


    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        student.setId(null); // đảm bảo không truyền id
        Student saved = repository.save(student);
        return ResponseEntity.status(201).body(saved);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody Student newStudent
    ) {
        return repository.findById(id)
                .map(student -> {
                    student.setFullName(newStudent.getFullName());
                    student.setEmail(newStudent.getEmail());
                    student.setGpa(newStudent.getGpa());
                    return ResponseEntity.ok(repository.save(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @PatchMapping("/{id}")
    public ResponseEntity<Student> patchStudent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {
        return repository.findById(id)
                .map(student -> {

                    if (updates.containsKey("fullName")) {
                        student.setFullName((String) updates.get("fullName"));
                    }

                    if (updates.containsKey("email")) {
                        student.setEmail((String) updates.get("email"));
                    }

                    if (updates.containsKey("gpa")) {
                        student.setGpa(Double.valueOf(updates.get("gpa").toString()));
                    }

                    return ResponseEntity.ok(repository.save(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}