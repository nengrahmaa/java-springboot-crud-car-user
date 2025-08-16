package com.tugas7.nengrahmawati.controllers;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.tugas7.nengrahmawati.models.CarUser;
import com.tugas7.nengrahmawati.services.CarUserService;

@Controller
public class CarUserController {
    @Autowired
    private CarUserService carUserService;

    @GetMapping("index")
    public String listCarUsers(Model model) {
        List<CarUser> carUser = carUserService.getCarUser();
        model.addAttribute("carUser", carUser);
        return "index";
    }

}
