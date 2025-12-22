package com.students.web_project.controller;

import com.students.web_project.dto.StudentDTO;
import com.students.web_project.service.GroupService;
import com.students.web_project.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Контроллер для работы со студентами.
 */
@Controller
@RequestMapping("/faculties/{facultyId}/groups/{groupId}/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final GroupService groupService;

    /**
     * Список студентов группы.
     */
    @GetMapping
    public String listStudents(@PathVariable Long facultyId,
                               @PathVariable Long groupId,
                               Model model) {
        model.addAttribute("group", groupService.getGroupById(groupId));
        model.addAttribute("students", studentService.getStudentsByGroup(groupId));
        model.addAttribute("facultyId", facultyId);
        return "students/list";
    }

    /**
     * Форма добавления нового студента.
     */
    @GetMapping("/new")
    public String showCreateForm(@PathVariable Long facultyId,
                                 @PathVariable Long groupId,
                                 Model model) {
        StudentDTO dto = new StudentDTO();
        dto.setGroupId(groupId);
        model.addAttribute("student", dto);
        model.addAttribute("group", groupService.getGroupById(groupId));
        model.addAttribute("facultyId", facultyId);
        model.addAttribute("title", "Добавить студента");
        return "students/form";
    }

    /**
     * Форма редактирования студента.
     */
    @GetMapping("/{studentId}/edit")
    public String showEditForm(@PathVariable Long facultyId,
                               @PathVariable Long groupId,
                               @PathVariable Long studentId,
                               Model model) {
        StudentDTO student = studentService.getStudentById(studentId);
        model.addAttribute("student", student);
        model.addAttribute("group", groupService.getGroupById(groupId));
        model.addAttribute("facultyId", facultyId);
        model.addAttribute("title", "Изменить данные студента");
        return "students/form";
    }

    /**
     * Сохранить студента.
     */
    @PostMapping("/save")
    public String saveStudent(@PathVariable Long facultyId,
                              @PathVariable Long groupId,
                              @ModelAttribute("student") @Valid StudentDTO studentDTO,
                              BindingResult bindingResult,
                              Model model) {
        studentDTO.setGroupId(groupId);

        if (bindingResult.hasErrors()) {
            model.addAttribute("group", groupService.getGroupById(groupId));
            model.addAttribute("facultyId", facultyId);
            model.addAttribute("title", studentDTO.getId() == null ? "Добавить студента" : "Изменить данные студента");
            return "students/form";
        }

        try {
            studentService.saveStudent(studentDTO);
        } catch (IllegalArgumentException ex) {
            bindingResult.rejectValue("birthDay", "invalidDate", ex.getMessage());
            model.addAttribute("group", groupService.getGroupById(groupId));
            model.addAttribute("facultyId", facultyId);
            model.addAttribute("title", studentDTO.getId() == null ? "Добавить студента" : "Изменить данные студента");
            return "students/form";
        }

        return "redirect:/faculties/" + facultyId + "/groups/" + groupId + "/students";
    }

    /**
     * Просмотр студента.
     */
    @GetMapping("/{studentId}")
    public String viewStudent(@PathVariable Long facultyId,
                              @PathVariable Long groupId,
                              @PathVariable Long studentId,
                              Model model) {
        model.addAttribute("student", studentService.getStudentById(studentId));
        model.addAttribute("group", groupService.getGroupById(groupId));
        model.addAttribute("facultyId", facultyId);
        return "students/view";
    }

    /**
     * Удалить студента.
     */
    @PostMapping("/{studentId}/delete")
    public String deleteStudent(@PathVariable Long facultyId,
                                @PathVariable Long groupId,
                                @PathVariable Long studentId) {
        studentService.deleteStudent(studentId);
        return "redirect:/faculties/" + facultyId + "/groups/" + groupId + "/students";
    }
}