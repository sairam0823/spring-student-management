package com.training.student.repository;

import com.training.student.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    /** Stores a new student, assigns its id and returns the stored record. */
    Student save(Student student);

    /** Returns all students, or an empty list. */
    List<Student> findAll();

    /** Returns an empty Optional if the id does not exist. */
    Optional<Student> findById(int id);

    /** Returns false if the id does not exist. */
    boolean update(Student student);

    /** Returns false if the id does not exist. */
    boolean deleteById(int id);
}
