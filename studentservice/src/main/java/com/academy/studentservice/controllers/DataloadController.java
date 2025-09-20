package com.academy.studentservice.controllers;

import com.academy.studentservice.services.LoadStudentDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
@Service
public class DataloadController {

    private final LoadStudentDataService loadStudentDataService;

    public DataloadController(LoadStudentDataService loadStudentDataService) {
        this.loadStudentDataService = loadStudentDataService;
    }

    // l.0 TODO CRUD - load student data works
    @GetMapping("/loadstudents")
    public ResponseEntity<String> loadStudentCsv() throws IOException {
        loadStudentDataService.loadCsvStudentDataFile();
        return ResponseEntity.ok("Student data inserted successfully!");
    }

}
