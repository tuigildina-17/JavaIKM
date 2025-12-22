package com.students.web_project.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Сущность учебной группы.
 * Связана с факультетом и студентами.
 */
@Entity
@Table(name = "student_group")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Group {

    /**
     * Идентификатор группы.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название группы (например, ФИТ-2025).
     */
    @Column(nullable = false)
    private String name;

    /**
     * Форма обучения.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EducationForm educationForm;

    /**
     * Фамилия тьютора (необязательное поле).
     */
    private String tutorLastName;

    /**
     * Имя тьютора (необязательное поле).
     */
    private String tutorFirstName;

    /**
     * Отчество тьютора (необязательное поле).
     */
    private String tutorMiddleName;

    /**
     * Фамилия старосты (необязательное поле).
     */
    private String headmanLastName;

    /**
     * Имя старосты (необязательное поле).
     */
    private String headmanFirstName;

    /**
     * Отчество старосты (необязательное поле).
     */
    private String headmanMiddleName;

    /**
     * Факультет, к которому относится группа.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "faculty_id", nullable = false)
    @ToString.Exclude
    private Faculty faculty;

    /**
     * Студенты данной группы.
     */
    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @Builder.Default
    private List<Student> students = new ArrayList<>();
}