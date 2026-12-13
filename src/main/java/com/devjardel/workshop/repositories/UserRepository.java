package com.devjardel.workshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devjardel.workshop.entities.User;

public interface UserRepository extends JpaRepository<User,Long> {

}
