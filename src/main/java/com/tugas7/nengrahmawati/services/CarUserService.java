package com.tugas7.nengrahmawati.services;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tugas7.nengrahmawati.models.*;

@Service
public class CarUserService {
    @Autowired
    private CarService carService;
    @Autowired 
    private UserService userService;

    public List<CarUser> getCarUser(){
        List<User> listUser = userService.getAllUser();
        List<Car> listCar = carService.getAllCars();

        List<CarUser> carUser = new ArrayList<>();
        carUser.add(new CarUser(listCar.get(0), listUser.get(0)));
        carUser.add(new CarUser(listCar.get(1), listUser.get(1)));
        carUser.add(new CarUser(listCar.get(2), listUser.get(2)));

        return carUser;
    }
}
