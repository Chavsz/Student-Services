package com.example.studentservice.service;

import com.example.studentservice.model.Student;
import com.example.studentservice.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

  private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

  private final StudentRepository studentRepository;

  // Constructor Injection — Spring injects the repository
  public StudentService(StudentRepository studentRepository) {
    this.studentRepository = studentRepository;
  }

  // GET all students
  public List<Student> getAllStudents() {
    logger.info("Fetching all student");
    List<Student> student = studentRepository.findAll();
    logger.info("Found {} students", student.size());
    return student;
  }

  // GET one student by ID
  public Student getStudentById(Long id) {
    logger.info("Fetching student with id: {}", id);
    return studentRepository.findById(id)
            .orElseThrow(() -> {
              logger.warn("Student not found with id {}", id);
              return new RuntimeException("Student not found with id: " + id);
            });
  }

  // POST — create new student
  public Student createStudent(Student student) {
    logger.info("Creating student: name={}, course={}", student.getName(), student.getCourse());
    Student saved = studentRepository.save(student);
    logger.info("Student Created with id: {}", saved.getId());
    return saved;
  }

  // PUT — update existing student
  public Student updateStudent(Long id, Student updatedStudent) {
    logger.info("Updating student with id: {}", id);
    Student existing = getStudentById(id);
    existing.setName(updatedStudent.getName());
    existing.setCourse(updatedStudent.getCourse());
    existing.setGrade(updatedStudent.getGrade());
    Student saved = studentRepository.save(existing);
    logger.info("Student updated: id={}, name={}", saved.getId(), saved.getName());
    return saved;
  }

  // DELETE
  public void deleteStudent(Long id) {
    logger.info("Deleting student with id: {}", id);
    Student existing = getStudentById(id);
    studentRepository.deleteById(existing.getId());
    logger.info("Student deleted; by= {}", id);
  }

  // Find by name
  public List <Student> getStudentsByName(String name) {
    logger.info("Searching student by name: {}", name);
    return studentRepository.findByName(name);
  }

  // Find by course
  public List <Student> getStudentsByCourse(String course) {
    logger.info("Searching student by course: {}", course);
    return studentRepository.findByCourse(course);
  }

  // Find by name containing keyword
  public List <Student> getStudentsByNameContaining(String keyword) {
    logger.info("Searching student with name containing:  {} ", keyword);
    return studentRepository.findByNameContaining(keyword);
  }

  // Find students with grade above a value
  public List <Student> getStudentsWithGradeAbove(Double grade) {
    logger.info("Searching students with grade greater than: {}", grade);
    return studentRepository.findByGradeGreaterThan(grade);
  }

  // Find students with grade below a value
  public List <Student> getStudentsWithGradeBelow(Double grade) {
    logger.info("Searching students with grade less than: {}", grade);
    return studentRepository.findByGradeLessThan(grade);
  }

  //Count students in a course
  public long countStudentsByCourse(String course) {
    logger.info("Counting student in course: {} ", course);
    long count = studentRepository.countByCourse(course);
    logger.info("Found {} student in course: {}", count, course);
    return count;
  }
}
