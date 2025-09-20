package com.academy.studentservice.repositories;


import com.academy.studentservice.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query(name = "SqlSearchStudentByStudentId")
    Student findByStudentId(@Param("studentId") Integer studentId);

    List<Student> findByFirstName(String name);

    // List<Student> findByFirstNameContaining(String name);

    //List<Student> findByEmailContainingIgnoreCase(String email);

}
