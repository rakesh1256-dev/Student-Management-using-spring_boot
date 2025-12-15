package com.student_management.student_management.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {
    public Student(int rollNo, String name, float percentage, String branch) {
        this.rollNo = rollNo;
        this.name = name;
        this.percentage = percentage;
        this.branch = branch;
    }

    public Student() {
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPercentage() {
        return percentage;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rollNo;

    @Column(name = "name")
    private String name;

    @Column(name = "percentage")
    private float percentage;

    @Column(name = "branch")
    private String branch;

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                ", percentage=" + percentage +
                ", branch='" + branch + '\'' +
                '}';
    }
}
