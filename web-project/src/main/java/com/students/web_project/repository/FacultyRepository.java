package com.students.web_project.repository;

import com.students.web_project.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий для работы с факультетами.
 */
@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Long> {
}