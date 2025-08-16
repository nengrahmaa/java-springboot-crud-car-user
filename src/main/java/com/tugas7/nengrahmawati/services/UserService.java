package com.tugas7.nengrahmawati.services;

import java.util.*;

import org.springframework.stereotype.Service;

import com.tugas7.nengrahmawati.models.User;

@Service
public class UserService {
    public List<User> getAllUser() {

        List<User> user = new ArrayList<>();
        user.add(new User(1, "Teguh", "Dakota No.8A"));
        user.add(new User(2, "Sandi", "Dakota No.8A"));
        user.add(new User(3, "Anggi", "Dakota No.8A"));
        return user;
    }
}