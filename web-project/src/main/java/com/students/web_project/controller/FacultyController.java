package com.students.web_project.controller;

import com.students.web_project.dto.FacultyDTO;
import com.students.web_project.service.FacultyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Контроллер для работы с факультетами.
 */
@Controller
@RequestMapping("/faculties")
@RequiredArgsConstructor
public class FacultyController {

    private final FacultyService facultyService;

    /**
     * Показать список факультетов.
     */
    @GetMapping
    public String listFaculties(Model model) {
        model.addAttribute("faculties", facultyService.getAllFaculties());
        return "faculties/list";
    }

    /**
     * Показать форму добавления нового факультета.
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("faculty", new FacultyDTO());
        model.addAttribute("title", "Добавить факультет");
        return "faculties/form";
    }

    /**
     * Показать форму редактирования факультета.
     */
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        FacultyDTO faculty = facultyService.getFacultyById(id);
        model.addAttribute("faculty", faculty);
        model.addAttribute("title", "Изменить факультет");
        return "faculties/form";
    }

    /**
     * Сохранить факультет (создание или редактирование).
     */
    @PostMapping("/save")
    public String saveFaculty(@ModelAttribute("faculty") @Valid FacultyDTO facultyDTO,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("title", facultyDTO.getId() == null ? "Добавить факультет" : "Изменить факультет");
            return "faculties/form";
        }
        facultyService.saveFaculty(facultyDTO);
        return "redirect:/faculties";
    }

    /**
     * Показать детальную информацию о факультете.
     */
    @GetMapping("/{id}")
    public String viewFaculty(@PathVariable Long id, Model model) {
        FacultyDTO faculty = facultyService.getFacultyById(id);
        model.addAttribute("faculty", faculty);
        return "faculties/view";
    }

    /**
     * Удалить факультет.
     */
    @PostMapping("/{id}/delete")
    public String deleteFaculty(@PathVariable Long id) {
        facultyService.deleteFaculty(id);
        return "redirect:/faculties";
    }
}