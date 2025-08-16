package com.tugas7.nengrahmawati.controllers;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.tugas7.nengrahmawati.models.User;
import com.tugas7.nengrahmawati.services.UserService;

@Controller
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("user")
    public String listUsers(Model model) {
        List<User> user = userService.getAllUser();
        model.addAttribute("user", user);
        return "user";
    }

}
