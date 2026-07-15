package com.Student.demo.StudentDatabase;

import jakarta.persistence.*;
import lombok.Data;
//import org.springframework.data.annotation.CreatedDate;

@Table(schema = "StudentData")
//@Data
@Entity
public class studentdb {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentid;

    public Long getStudentid() {
        return studentid;
    }

    public void setStudentid(Long studentid) {
        this.studentid = studentid;
    }

    private String StudentName;
    private String StudentDOB;
    private String StudentGender;
    private String StudentPhone;
    private String StudentEmail;
    private String StudentAddress;
    private String StudentFatherName;
    private String StudentMotherName;



    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public Long getId() {
        return studentid;
    }

    public void setId(Long id) {
        this.studentid = id;
    }

    public String getStudentDOB() {
        return StudentDOB;
    }

    public void setStudentDOB(String studentDOB) {
        StudentDOB = studentDOB;
    }

    public String getStudentGender() {
        return StudentGender;
    }

    public void setStudentGender(String studentGender) {
        StudentGender = studentGender;
    }

    public String getStudentPhone() {
        return StudentPhone;
    }

    public void setStudentPhone(String studentPhone) {
        StudentPhone = studentPhone;
    }

    public String getStudentEmail() {
        return StudentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        StudentEmail = studentEmail;
    }

    public String getStudentAddress() {
        return StudentAddress;
    }

    public void setStudentAddress(String studentAddress) {
        StudentAddress = studentAddress;
    }

    public String getStudentFatherName() {
        return StudentFatherName;
    }

    public void setStudentFatherName(String studentFatherName) {
        StudentFatherName = studentFatherName;
    }

    public String getStudentMotherName() {
        return StudentMotherName;
    }

    public void setStudentMotherName(String studentMotherName) {
        StudentMotherName = studentMotherName;
    }



}
