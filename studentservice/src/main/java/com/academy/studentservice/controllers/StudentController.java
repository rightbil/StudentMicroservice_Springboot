package com.academy.studentservice.controllers;
import com.academy.studentservice.models.Student;
import com.academy.studentservice.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@Controller
@RequestMapping("")
@CrossOrigin(origins = "http://localhost:4200")// send me anything and I will handle the security
public class StudentController {


    @Autowired
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;

    }


    // l.1 TODO CRUD - get works
    @GetMapping("/showAllStudents")
    public ResponseEntity<List<Student>> showAllStudentspm() {
        List<Student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    // l.2 TODO CRUD - find by id works
    @GetMapping("/findStudentById/{studentId}")
    public ResponseEntity<Student> findStudent(@PathVariable Integer studentId) {
        Student student = studentService.findStudentById(studentId);
        if (student != null) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.notFound().build();
    }

    // 1.3 TODO  CRUD - add  works
    @PostMapping("/addNewStudent")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        try {
            Student newStudent = studentService.saveStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(newStudent);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }

    }

    // 1.4 TODO CRUD -update works
    @PutMapping("/updateStudentById/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Integer studentId, @RequestBody Student updatedStudent) {

        return studentService.updateStudent(studentId, updatedStudent).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 1.5 TODO CRUD -delete works
    @DeleteMapping("deleteStudentById/{studentId}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Integer studentId) {
        boolean deleted = studentService.deleteStudentById(studentId);

        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 1.6 TODO CRUD -findByFirstName by name
    @GetMapping("/findByFirstName")
    public ResponseEntity<List<Student>> findByFirstName(String searchName) {
        List<Student> student = studentService.findByFirstName(searchName);
        System.out.println("student" + student);
        if (student != null) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.notFound().build();
    }

    // 1.7 TODO CRUD -total number of students works
    @GetMapping("/numberOfStudents")
    public long numberOfStudents() {
        return studentService.numberOfStudents();
    }

    // 1.8 TODO CRUD -count of students by year works
    @GetMapping("/year")
    public Map<Integer, Long> countOfStudentsByYear() {
        return studentService.countOfStudentsByYear();

    }
}