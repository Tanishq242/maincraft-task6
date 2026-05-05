package com.maincrafts.contactmanagement.repository;

import com.maincrafts.contactmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}
