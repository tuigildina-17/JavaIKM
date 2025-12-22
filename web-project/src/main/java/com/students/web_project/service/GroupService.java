package com.students.web_project.service;

import com.students.web_project.dto.GroupDTO;
import com.students.web_project.entity.Faculty;
import com.students.web_project.entity.Group;
import com.students.web_project.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Сервис для работы с группами.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class GroupService {

    private final GroupRepository groupRepository;
    private final FacultyService facultyService;

    /**
     * Получить список групп по факультету.
     */
    @Transactional(readOnly = true)
    public List<GroupDTO> getGroupsByFaculty(Long facultyId) {
        Faculty faculty = facultyService.getFacultyEntity(facultyId);
        return groupRepository.findByFaculty(faculty).stream()
                .map(this::toDtoWithCounts)
                .collect(Collectors.toList());
    }

    /**
     * Получить группу по id.
     */
    @Transactional(readOnly = true)
    public GroupDTO getGroupById(Long id) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Группа не найдена, id=" + id));
        return toDtoWithCounts(group);
    }

    /**
     * Создать или обновить группу.
     */
    public GroupDTO saveGroup(GroupDTO dto) {
        Faculty faculty = facultyService.getFacultyEntity(dto.getFacultyId());

        Group group;
        if (dto.getId() != null) {
            group = groupRepository.findById(dto.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Группа не найдена, id=" + dto.getId()));
        } else {
            group = new Group();
            group.setFaculty(faculty);
        }

        group.setName(dto.getName());
        group.setEducationForm(dto.getEducationForm());

        group.setTutorLastName(nullIfBlank(dto.getTutorLastName()));
        group.setTutorFirstName(nullIfBlank(dto.getTutorFirstName()));
        group.setTutorMiddleName(nullIfBlank(dto.getTutorMiddleName()));

        group.setHeadmanLastName(nullIfBlank(dto.getHeadmanLastName()));
        group.setHeadmanFirstName(nullIfBlank(dto.getHeadmanFirstName()));
        group.setHeadmanMiddleName(nullIfBlank(dto.getHeadmanMiddleName()));

        Group saved = groupRepository.save(group);
        return toDtoWithCounts(saved);
    }

    /**
     * Удалить группу по id.
     */
    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }

    private String nullIfBlank(String value) {
        return (value == null || value.isBlank()) ? null : value.trim();
    }

    /**
     * Преобразование сущности группы в DTO с подсчётом количества студентов.
     */
    private GroupDTO toDtoWithCounts(Group group) {
        long studentCount = group.getStudents().size();
        return GroupDTO.builder()
                .id(group.getId())
                .facultyId(group.getFaculty().getId())
                .name(group.getName())
                .educationForm(group.getEducationForm())
                .tutorLastName(group.getTutorLastName())
                .tutorFirstName(group.getTutorFirstName())
                .tutorMiddleName(group.getTutorMiddleName())
                .headmanLastName(group.getHeadmanLastName())
                .headmanFirstName(group.getHeadmanFirstName())
                .headmanMiddleName(group.getHeadmanMiddleName())
                .studentCount(studentCount)
                .facultyName(group.getFaculty().getName())
                .build();
    }

    /**
     * Получить сущность группы по id.
     */
    @Transactional(readOnly = true)
    public Group getGroupEntity(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Группа не найдена, id=" + id));
    }
}