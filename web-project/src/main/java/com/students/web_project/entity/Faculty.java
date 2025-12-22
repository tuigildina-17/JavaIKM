package com.students.web_project.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Сущность факультета.
 * Содержит информацию о факультете и связанные группы.
 */
@Entity
@Table(name = "faculties")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Faculty {

    /**
     * Идентификатор факультета.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Название факультета.
     */
    @Column(nullable = false, unique = true)
    private String name;

    /**
     * Фамилия декана (необязательное поле).
     */
    private String deanLastName;

    /**
     * Имя декана (необязательное поле).
     */
    private String deanFirstName;

    /**
     * Отчество декана (необязательное поле).
     */
    private String deanMiddleName;

    /**
     * Список групп, относящихся к факультету.
     */
    @OneToMany(mappedBy = "faculty", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @Builder.Default
    private List<Group> groups = new ArrayList<>();
}