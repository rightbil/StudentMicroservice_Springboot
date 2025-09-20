package com.academy.studentservice.services;


import com.academy.studentservice.models.Student;

import com.academy.studentservice.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentService() {
    }

    // 1.1 CRUD - get
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // l.2 TODO CRUD - find by id works
    public Student findStudentById(Integer studentId) {
        return studentRepository.findByStudentId(studentId);
    }

    // l.3 TODO CRUD - add works
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // 1.4 TODO CRUD -update works
    public Optional<Student> updateStudent(Integer studentId, Student updateStudent) {
        return studentRepository.findById(studentId).map(existingStudent -> {
            existingStudent.setFirstName(updateStudent.getFirstName());
            existingStudent.setMiddleName(updateStudent.getMiddleName());
            existingStudent.setLastName(updateStudent.getLastName());
            existingStudent.setDateOfBirth(updateStudent.getDateOfBirth());
            existingStudent.setGender(updateStudent.getGender());
            existingStudent.setRegistrationDate(updateStudent.getRegistrationDate());
            existingStudent.setPhone(updateStudent.getPhone());
            existingStudent.setKifleKetema(updateStudent.getKifleKetema());
            existingStudent.setKebele(updateStudent.getKebele());
            existingStudent.setHouseNumber(updateStudent.getHouseNumber());
            existingStudent.setPhone(updateStudent.getPhone());
            existingStudent.setComment(updateStudent.getComment());
            return studentRepository.save(existingStudent);
        });
    }

    // 1.5 TODO CRUD -delete works
    public boolean deleteStudentById(Integer studentId) {

        if (studentRepository.existsById(studentId)) {

            studentRepository.deleteById(studentId);
            return true;
        }
        return false;
    }

    // 1.6 TODO CRUD -findByFirstName works
    public List<Student> findByFirstName(String searchName) {
        return studentRepository.findByFirstName(searchName);
    }

    // 1.7 TODO CRUD -total number of students works
    public long numberOfStudents() {
        return studentRepository.count();

    }

    // 1.8 TODO CRUD - count of students by year works
    public Map<Integer, Long> countOfStudentsByYear() {

        return studentRepository.findAll().stream().collect(Collectors.groupingBy(student -> student.getDateOfBirth().getYear(), Collectors.counting()

        ));
    }
}
