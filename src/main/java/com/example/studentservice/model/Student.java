package com.example.studentservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "student")
public class Student {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "Name is Required")
  private String name;

  @NotBlank(message = "Course is Required")
  private String course;

//  @NotBlank(message = "College is required")
//  private String collage;

  @NotNull(message = "Grade is required")
  @DecimalMin(value = "1.0", message = "Grade must be at least 1.0")
  @DecimalMax(value = "5.0", message = "Grade must be at most 5.0")
  private double grade;

  public Student() {

  }

  public Student(String name, String course, double grade) {
    this.name = name;
    this.course = course;
    this.grade = grade;
  }

  //Getters
  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getCourse() {
    return course;
  }

  public double getGrade() {
    return grade;
  }

  //Setters

  public void setId(Long id) {
    this.id = id;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setCourse(String course) {
    this.course = course;
  }

  public void setGrade(Double grade) {
    this.grade = grade;
  }
}