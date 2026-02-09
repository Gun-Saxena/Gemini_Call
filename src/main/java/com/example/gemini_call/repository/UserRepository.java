package com.example.gemini_call.repository;

import com.example.gemini_call.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository <UserModel, String> {
}
