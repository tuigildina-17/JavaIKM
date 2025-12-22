package com.students.web_project.repository;

import com.students.web_project.entity.Group;
import com.students.web_project.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для работы со студентами.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Найти всех студентов по группе.
     */
    List<Student> findByGroup(Group group);
}