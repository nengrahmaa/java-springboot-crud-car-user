package com.tugas7.nengrahmawati.controllers;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.tugas7.nengrahmawati.models.Car;
import com.tugas7.nengrahmawati.services.CarService;

@Controller
public class CarController {
    @Autowired
    private CarService carService;

    @GetMapping("car")
    public String listCars(Model model) {
        List<Car> cars = carService.getAllCars();
        model.addAttribute("cars", cars);
        return "car";
    }
}
