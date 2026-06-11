package com.nobitha.SpringJDBCExample.service;

import com.nobitha.SpringJDBCExample.model.Student;
import com.nobitha.SpringJDBCExample.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {


    private StudentRepo studentRepo;
    public void addStudent(Student s) {
        System.out.println("StudentService.addStudent() method is called..");
        studentRepo.save(s);
    }

    public StudentRepo getStudentRepo() {
        return studentRepo;
    }

    @Autowired
    public void setStudentRepo(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public List<Student> getStudents() {
        return studentRepo.findAll();
    }
}
