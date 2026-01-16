package com.lbartem.todolistapp;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class OperationController {

    private List<String> tasks = new ArrayList<String>();

    @GetMapping("/index")
    public String greetingForm(Model model) {
        model.addAttribute("index", new Operation(tasks));
        return "index";
    }

    @PostMapping("/index")
    public String greetingSubmit(@ModelAttribute Operation op, Model model) {
        tasks.addAll(op.getTasks());
        op.setTasks(tasks);
        model.addAttribute("index", op);
        return "index";
    }
}
