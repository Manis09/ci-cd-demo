package com.example.ci_cd_demo.service;

import com.example.ci_cd_demo.entity.Users;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {

    private final List<Users> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public UserService(){
        users.add(new Users(idGenerator.incrementAndGet(),
                "Manish",
                "Bhopal",
                "manish@example.com"));

        users.add(new Users(idGenerator.incrementAndGet(),
                "Avinash",
                "Beed",
                "avinash@example.com"));
    }

    public List<Users> getAllUser(){
        return users;
    }

    public Users getUserById(Long id){
        return users.stream()
                .filter(users1 -> users1.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Users createUser(Users user){
        user.setId(idGenerator.incrementAndGet());
        users.add(user);
        return user;
    }
}
