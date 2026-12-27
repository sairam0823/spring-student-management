package com.training.student.service;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;
import java.util.List;
import java.util.NoSuchElementException;

public class StudentService {
    private final StudentRepository repository;

    // Constructor injection: Spring passes the repository in.
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student registerStudent(String fullName, String email, String course, int age) {
        Student student = new Student(0, fullName, email, course, age);
        validate(student);
        return repository.save(student);
    }

    public List<Student> listStudents() {
        return repository.findAll();
    }

    public void displayStudents() {
        List<Student> students = listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        }
        students.forEach(System.out::println);
    }

    public Student findStudent(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("No student with id " + id));
    }

    public void updateStudent(Student student) {
        findStudent(student.getId());
        validate(student);
        repository.update(student);
    }

    public void deleteStudent(int id) {
        if (!repository.deleteById(id)) {
            throw new NoSuchElementException("No student with id " + id);
        }
    }

    // Business rules. Also trims spaces before saving.
    private void validate(Student s) {
        String name = clean(s.getFullName());
        String email = clean(s.getEmail());
        String course = clean(s.getCourse());

        if (name.length() < 2) {
            throw new IllegalArgumentException("Full name needs at least 2 characters.");
        }
        if (!email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new IllegalArgumentException("Email is not valid.");
        }
        boolean taken = repository.findAll().stream()
                .anyMatch(o -> o.getId() != s.getId() && o.getEmail().equalsIgnoreCase(email));
        if (taken) {
            throw new IllegalArgumentException("Email is already used.");
        }
        if (course.isEmpty()) {
            throw new IllegalArgumentException("Course is required.");
        }
        if (s.getAge() < 16 || s.getAge() > 100) {
            throw new IllegalArgumentException("Age must be from 16 to 100.");
        }
        s.setFullName(name);
        s.setEmail(email);
        s.setCourse(course);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
