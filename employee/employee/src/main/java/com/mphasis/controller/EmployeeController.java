package com.mphasis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.mphasis.dto.EmployeeDTO;
import com.mphasis.services.EmployeeService;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/")
    public String viewHomePage(Model model) {

        List<EmployeeDTO> list = service.getAllEmployees();
        model.addAttribute("employees", list);

        return "index";
    }

    @GetMapping("/add")
    public String addEmployee(Model model) {

        model.addAttribute("employee", new EmployeeDTO());
        return "add-employee";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute EmployeeDTO dto) {

        service.saveEmployee(dto);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editEmployee(@PathVariable Long id, Model model) {

        model.addAttribute("employee", service.getEmployeeById(id));

        return "edit-employee";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        service.deleteEmployee(id);

        return "redirect:/";
    }

}