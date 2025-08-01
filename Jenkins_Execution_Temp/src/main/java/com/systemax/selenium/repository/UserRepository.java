package com.systemax.selenium.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.systemax.selenium.model.Users;

public interface UserRepository extends MongoRepository<Users, String> {
}

