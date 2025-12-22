package com.students.web_project.service;

import com.students.web_project.dto.FacultyDTO;
import com.students.web_project.entity.Faculty;
import com.students.web_project.entity.Group;
import com.students.web_project.repository.FacultyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Сервис для работы с факультетами.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class FacultyService {

    private final FacultyRepository facultyRepository;

    /**
     * Получить список всех факультетов с подсчитанными группами и студентами.
     */
    @Transactional(readOnly = true)
    public List<FacultyDTO> getAllFaculties() {
        return facultyRepository.findAll().stream()
                .map(this::toDtoWithCounts)
                .collect(Collectors.toList());
    }

    /**
     * Получить факультет по id в виде DTO.
     */
    @Transactional(readOnly = true)
    public FacultyDTO getFacultyById(Long id) {
        Faculty faculty = facultyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Факультет не найден, id=" + id));
        return toDtoWithCounts(faculty);
    }

    /**
     * Создать или обновить факультет из DTO.
     */
    public FacultyDTO saveFaculty(FacultyDTO dto) {
        Faculty faculty;
        if (dto.getId() != null) {
            faculty = facultyRepository.findById(dto.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Факультет не найден, id=" + dto.getId()));
        } else {
            faculty = new Faculty();
        }

        faculty.setName(dto.getName());
        faculty.setDeanLastName(nullIfBlank(dto.getDeanLastName()));
        faculty.setDeanFirstName(nullIfBlank(dto.getDeanFirstName()));
        faculty.setDeanMiddleName(nullIfBlank(dto.getDeanMiddleName()));

        Faculty saved = facultyRepository.save(faculty);
        return toDtoWithCounts(saved);
    }

    /**
     * Удалить факультет по id.
     */
    public void deleteFaculty(Long id) {
        facultyRepository.deleteById(id);
    }

    private String nullIfBlank(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }

    /**
     * Преобразование сущности в DTO с подсчётом количества групп и студентов.
     */
    private FacultyDTO toDtoWithCounts(Faculty faculty) {
        long groupCount = faculty.getGroups().size();
        long studentCount = faculty.getGroups().stream()
                .mapToLong(g -> g.getStudents().size())
                .sum();

        return FacultyDTO.builder()
                .id(faculty.getId())
                .name(faculty.getName())
                .deanLastName(faculty.getDeanLastName())
                .deanFirstName(faculty.getDeanFirstName())
                .deanMiddleName(faculty.getDeanMiddleName())
                .groupCount(groupCount)
                .studentCount(studentCount)
                .build();
    }

    /**
     * Найти сущность факультета по id (для внутренних вызовов).
     */
    @Transactional(readOnly = true)
    public Faculty getFacultyEntity(Long id) {
        return facultyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Факультет не найден, id=" + id));
    }
}