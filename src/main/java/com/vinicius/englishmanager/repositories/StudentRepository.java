package com.vinicius.englishmanager.repositories;

import com.vinicius.englishmanager.model.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
