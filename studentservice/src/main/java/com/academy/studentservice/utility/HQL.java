package com.academy.studentservice.utility;


import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
@NamedQueries({@NamedQuery(name = "SqlSearchRecordsByStudentId", query = "FROM StudentRecord r where r.StudentId=:studentid") // JPQL - java persistentce Query languege
        , @NamedQuery(name = "sqlDeleteStudentByStudentId", query = "DELETE FROM Student p where p.studentId =:studentId"),// check param names here
})
public class HQL {}