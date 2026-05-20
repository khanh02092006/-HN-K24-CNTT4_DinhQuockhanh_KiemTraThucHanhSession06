package com.re.miniprojects1.repository;

import com.re.miniprojects1.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}