package com.dt.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dt.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
