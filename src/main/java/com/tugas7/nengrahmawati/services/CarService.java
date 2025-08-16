package com.tugas7.nengrahmawati.services;

import java.util.*;
import org.springframework.stereotype.Service;

import com.tugas7.nengrahmawati.models.Car;

@Service
public class CarService {
    public List<Car> getAllCars() {
        List<Car> car = new ArrayList<>();
        car.add(new Car(1, "LAND ROVER", "RANGE ROVER SV", 2019, "White"));
        car.add(new Car(2, "Toyota", "Avanza", 2015, "White"));
        car.add(new Car(3, "Toyota", "KIJANG INNOVA ZENIX 2.0 G CVT", 2020, "Brown"));
        return car;
    }
}