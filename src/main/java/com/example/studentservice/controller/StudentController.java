package com.example.studentservice.controller;

import com.example.studentservice.model.Student;
import com.example.studentservice.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

  private final StudentService studentService;

  public StudentController(StudentService studentService) {
    this.studentService = studentService;
  }

  // GET /api/students — get all students
  @GetMapping
  public List<Student> getAllStudents() {
    return studentService.getAllStudents();
  }

  // GET /api/students/{id} — get one student
  @GetMapping("/{id}")
  public Student getStudentById(@PathVariable Long id) {
    return studentService.getStudentById(id);
  }

  // POST /api/students — create a student
  @PostMapping
  public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
    Student created = studentService.createStudent(student);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  // PUT /api/students/{id} — update a student
  @PutMapping("/{id}")
  public Student updateStudent(@PathVariable Long id, @Valid @RequestBody Student student) {
    return studentService.updateStudent(id, student);
  }

  // DELETE /api/students/{id} — delete a student
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
    studentService.deleteStudent(id);
    return ResponseEntity.noContent().build();
  }

  // GET /api/students/search/name/{name}
  @GetMapping("/search/name/{name}")
  public List<Student> getStudentsByName(@PathVariable String name) {
    return studentService.getStudentsByName(name);
  }
  // GET /api/students/search/course/{course}
  @GetMapping("/search/course/{course}")
  public List<Student> getStudentsByCourse(@PathVariable String course) {
    return studentService.getStudentsByCourse(course);
  }

  // GET /api/students/search/name-contains?keyword=Juan
  @GetMapping("/search/name-contains")
  public List<Student> getStudentsByNameContaining(@RequestParam String keyword) {
  return studentService.getStudentsByNameContaining(keyword);
  }

  // GET /api/students/search/grade-below?grade=2.0
  @GetMapping("/search/grade-below")
  public List<Student> getStudentsWithBelowAbove(@RequestParam Double grade) {
    return studentService.getStudentsWithGradeBelow(grade);
  }

  // GET /api/students/search/grade-above?grade=2.0
  @GetMapping("/search/grade-above")
  public List<Student> getStudentsWithGradeAbove(@RequestParam Double grade) {
    return studentService.getStudentsWithGradeAbove(grade);
  }
  // GET /api/students/search/course-count?course=Computer Science
  @GetMapping("/search/course-count")
  public long countStudentsByCourse(@RequestParam String course) {
    return studentService.countStudentsByCourse(course);
  }


}
