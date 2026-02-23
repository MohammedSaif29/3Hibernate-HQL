package com.klu.hibernateHQLDemo1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Student_info")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Student_RollNo")
    private int studentRollNo;

    @Column(name = "Student_Name", length = 100)
    private String studentName;

    @Column(name = "Student_Marks")
    private int marks;

    // ✅ Mandatory no-argument constructor
    public Student() {
    }

    // ✅ Parameterized constructor (NO roll number)
    public Student(String studentName, int marks) {
        this.studentName = studentName;
        this.marks = marks;
    }

    // Getters & Setters
    public int getStudentRollNo() {
        return studentRollNo;
    }

    public void setStudentRollNo(int studentRollNo) {
        this.studentRollNo = studentRollNo;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student [studentRollNo=" + studentRollNo +
               ", studentName=" + studentName +
               ", marks=" + marks + "]";
    }
}