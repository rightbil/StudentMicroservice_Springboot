package com.academy.studentservice.services;

import com.academy.studentservice.models.Student;
import com.academy.studentservice.repositories.StudentRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.List;

@Service
public class LoadStudentDataService {
    private final StudentRepository studentRepository;

    @Value("${student.csv.file.name}")
    private String studentcsvfilename;

    public LoadStudentDataService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void loadCsvStudentDataFile() {

        try {

            // TODO just for exploring if manual is needed
            //  Properties props = new Properties();
            // props.load(new FileInputStream("src/main/resources/application.properties"));
            // String path = props.getProperty("csv.path").trim(); // trim it!
            // Resource resource = new ClassPathResource(path);

            // ClassPathResource refers that everything under resource files will be included in the jar file of this project
            //CSVReader reader = new CSVReader(new InputStreamReader(new ClassPathResource("data/student.csv").getInputStream()));
            //TODO new File("C:/path/to/student.csv"); if we need to upload from other location
            System.out.println(studentcsvfilename + "student.csv.file.name");
            ClassPathResource resource = new ClassPathResource(studentcsvfilename.trim());
            System.out.println("resource" + resource);
            CSVReader csvReader = new CSVReader(new InputStreamReader(resource.getInputStream()));

            String[] line;
            boolean isHeader = true;
            while ((line = csvReader.readNext()) != null) {

                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                // Optionally, also skip lines where all fields are blank
                boolean allBlank = true;
                for (String field : line) {
                    if (field != null && !field.trim().isEmpty()) {
                        allBlank = false;
                        break;
                    }
                }
                if (allBlank)
                    continue;
                Integer studentId = Integer.parseInt(line[0]);                      // 1
                String firstName = line[1].trim();                                  // 2
                String middleName = line[2].trim();                                 // 3
                String lastName = line[3].trim();                                   // 4
                LocalDate dateOfBirth = LocalDate.parse(line[4].trim());            // 5
                String gender = line[5].trim();                                     // 6
                LocalDate registrationDate = LocalDate.parse(line[6].trim());       // 7
                String photo = line[7];                                             // 8
                String kifleKetema = line[8];                                       // 9
                String kebele = line[9];                                            // 10
                String houseNumber = line[10];                                      // 11
                String phone = line[11];                                            // 12
                String comment = line[12];                                          // 13
                boolean isActive = Boolean.parseBoolean(line[13]);                  // 14
                Student student = new Student(studentId, firstName, middleName, lastName, dateOfBirth, gender, registrationDate, photo, kifleKetema, kebele, houseNumber, phone, comment, isActive);
                studentRepository.save(student);
            }
        } catch (NumberFormatException nfe) {
            nfe.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //TODO remove this method if we decide to go with csv file loading -
    public void loadJSONStudentDataFile() throws IOException {
        // TODO - currently not functional but if needed to laod data from Json format instead of a csv
        // https://csvjson.com/csv2json is where we can convert csv to json
        ObjectMapper mapper = new ObjectMapper();
        // InputStream inputStream = new FileInputStream("studentdata.json");
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("data/studentdata.json");
        if (inputStream == null) {
            throw new FileNotFoundException("File not found in resources folder");
        }
        // BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        TypeReference<List<Student>> typeRef = new TypeReference<>() {};
        List<Student> people = mapper.readValue(inputStream, typeRef);
        studentRepository.saveAll(people);
    }
}



