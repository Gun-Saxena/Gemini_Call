package com.example.gemini_call.service;

import com.example.gemini_call.model.UserModel;
import com.example.gemini_call.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    //create
    public UserModel addRequest(UserModel userModel){
        String response="This is the response from Gemini";
        userModel.setResponse(response);
        return repository.save(userModel);
    }
}
