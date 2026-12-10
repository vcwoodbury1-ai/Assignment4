package com.example.gradesubmission;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GradeController {

    List<Grade> studentGrades = Arrays.asList(
        new Grade("Emma", "Lee", "Biology", "92", "A-"),
        new Grade("Jacob", "Smith", "Calculus", "85", "B"),
        new Grade("Olivia", "Brown", "History", "97", "A+"),
        new Grade("Liam", "Garcia", "Chemistry", "78", "C+"),
        new Grade("Ava", "Martinez", "English", "88", "B+")
    );

    @GetMapping("/grades")
    public String getGrades(Model model) {
        model.addAttribute("grades", studentGrades);
        return "grades";
    }
}