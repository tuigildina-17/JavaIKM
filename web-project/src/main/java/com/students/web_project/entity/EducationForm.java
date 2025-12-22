package com.students.web_project.entity;

/**
 * Форма обучения для группы.
 */
public enum EducationForm {
    OCHNAYA("Очная"),
    OCHNO_ZAOCHNAYA("Очно-заочная"),
    ZAOCHNAYA("Заочная");

    private final String title;

    EducationForm(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}