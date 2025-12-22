package com.students.web_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Контроллер для главной страницы.
 * Перенаправляет на список факультетов.
 */
@Controller
public class HomeController {

    /**
     * Корневой URL перенаправляется на страницу факультетов.
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/faculties";
    }
}