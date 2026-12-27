package com.training.student.repository;

import com.training.student.model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryStudentRepository implements StudentRepository {
    private final List<Student> students = new ArrayList<>();
    private int nextId = 1;

    // Copies stop callers from changing stored data without calling update().
    private Student copy(Student s) {
        return new Student(s.getId(), s.getFullName(), s.getEmail(), s.getCourse(), s.getAge());
    }

    @Override
    public Student save(Student student) {
        Student stored = copy(student);
        stored.setId(nextId++);
        students.add(stored);
        return copy(stored);
    }

    @Override
    public List<Student> findAll() {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            result.add(copy(s));
        }
        return result;
    }

    @Override
    public Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().map(this::copy);
    }

    @Override
    public boolean update(Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, copy(student));
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteById(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
}
