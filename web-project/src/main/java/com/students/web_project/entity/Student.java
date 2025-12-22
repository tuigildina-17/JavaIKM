package com.students.web_project.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Сущность студента.
 * Хранит ФИО, дату рождения и принадлежность к группе.
 */
@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    /**
     * Идентификатор студента.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Фамилия студента.
     */
    @Column(nullable = false)
    private String lastName;

    /**
     * Имя студента.
     */
    @Column(nullable = false)
    private String firstName;

    /**
     * Отчество студента (необязательное поле).
     */
    private String middleName;

    /**
     * Дата рождения студента.
     */
    @Column(nullable = false)
    private LocalDate birthDate;

    /**
     * Группа, в которой обучается студент.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    @ToString.Exclude
    private Group group;
}