package com.students.web_project.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * DTO для работы с факультетами в веб-слое.
 * Содержит основную информацию и вычисляемые значения (количество групп и студентов).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacultyDTO {

    private Long id;

    /**
     * Название факультета.
     */
    @NotBlank(message = "Название факультета не может быть пустым")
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
     * Количество групп на факультете (вычисляется автоматически).
     */
    private long groupCount;

    /**
     * Количество студентов на факультете (вычисляется автоматически).
     */
    private long studentCount;
}