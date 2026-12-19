package com.example.configurationPractice;

import org.springframework.boot.context.properties.ConfigurationProperties;


@ConfigurationProperties(prefix = "student")
public class StudentProperties {

    private final String name;
    private int age;
    private String department;
    private String college;
    private double cgpa;

    public String getName() {
        return name;
    }

    public StudentProperties(String name){
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }
}
