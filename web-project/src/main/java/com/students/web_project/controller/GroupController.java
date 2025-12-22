package com.students.web_project.controller;

import com.students.web_project.dto.GroupDTO;
import com.students.web_project.entity.EducationForm;
import com.students.web_project.service.FacultyService;
import com.students.web_project.service.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Контроллер для работы с группами.
 */
@Controller
@RequestMapping("/faculties/{facultyId}/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;
    private final FacultyService facultyService;

    /**
     * Список групп по факультету.
     */
    @GetMapping
    public String listGroups(@PathVariable Long facultyId, Model model) {
        model.addAttribute("faculty", facultyService.getFacultyById(facultyId));
        model.addAttribute("groups", groupService.getGroupsByFaculty(facultyId));
        return "groups/list";
    }

    /**
     * Форма добавления новой группы.
     */
    @GetMapping("/new")
    public String showCreateForm(@PathVariable Long facultyId, Model model) {
        GroupDTO dto = new GroupDTO();
        dto.setFacultyId(facultyId);
        model.addAttribute("group", dto);
        model.addAttribute("educationForms", EducationForm.values());
        model.addAttribute("title", "Добавить группу");
        return "groups/form";
    }

    /**
     * Форма редактирования группы.
     */
    @GetMapping("/{groupId}/edit")
    public String showEditForm(@PathVariable Long facultyId,
                               @PathVariable Long groupId,
                               Model model) {
        GroupDTO group = groupService.getGroupById(groupId);
        model.addAttribute("group", group);
        model.addAttribute("educationForms", EducationForm.values());
        model.addAttribute("title", "Изменить группу");
        return "groups/form";
    }

    /**
     * Сохранение группы.
     */
    @PostMapping("/save")
    public String saveGroup(@PathVariable Long facultyId,
                            @ModelAttribute("group") @Valid GroupDTO groupDTO,
                            BindingResult bindingResult,
                            Model model) {
        groupDTO.setFacultyId(facultyId);

        if (bindingResult.hasErrors()) {
            model.addAttribute("educationForms", EducationForm.values());
            model.addAttribute("title", groupDTO.getId() == null ? "Добавить группу" : "Изменить группу");
            return "groups/form";
        }

        groupService.saveGroup(groupDTO);
        return "redirect:/faculties/" + facultyId + "/groups";
    }

    /**
     * Просмотр информации о группе.
     */
    @GetMapping("/{groupId}")
    public String viewGroup(@PathVariable Long facultyId,
                            @PathVariable Long groupId,
                            Model model) {
        model.addAttribute("faculty", facultyService.getFacultyById(facultyId));
        model.addAttribute("group", groupService.getGroupById(groupId));
        return "groups/view";
    }

    /**
     * Удалить группу.
     */
    @PostMapping("/{groupId}/delete")
    public String deleteGroup(@PathVariable Long facultyId,
                              @PathVariable Long groupId) {
        groupService.deleteGroup(groupId);
        return "redirect:/faculties/" + facultyId + "/groups";
    }
}