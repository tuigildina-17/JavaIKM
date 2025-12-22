package com.students.web_project.repository;

import com.students.web_project.entity.Faculty;
import com.students.web_project.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Репозиторий для работы с группами.
 */
@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {

    /**
     * Найти все группы по факультету.
     */
    List<Group> findByFaculty(Faculty faculty);
}