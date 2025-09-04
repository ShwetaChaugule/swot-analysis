package com.swotanalysis.controller;

import com.swotanalysis.service.SwotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class SwotController
{
    @Autowired
    private SwotService swotService;

    @GetMapping("/")
    public String getFormInputs(Model model)
    {
        model.addAttribute("message","Welcome To Swot Analyzer");
        //view page to display input
        return "input";
    }

    @PostMapping("/addData")
    public String addFormInput(Model model, @RequestParam List<String> strengths, @RequestParam List<String> weakness, @RequestParam List<String> opportunities, @RequestParam List<String> threats)
    {
        model.addAttribute("strengths",strengths);
        model.addAttribute("weakness",weakness);
        model.addAttribute("opportunities",opportunities);
        model.addAttribute("threats",threats);

        String suggest = swotService.addDescription(strengths, threats);
        model.addAttribute("suggestion", suggest);

        return "submit";
    }
}
