package com.example.gemini_call.controller;

import com.example.gemini_call.model.UserModel;
import com.example.gemini_call.service.UserService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins="*")
@RestController
public class UserController {
    private final UserService service;
    public UserController(UserService service) {
        this.service = service;
    }

    //create function API

    @PostMapping("/add-request")
    public UserModel addRequest( UserModel userModel){
        return service.addRequest(userModel);
    }
}
