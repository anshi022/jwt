package com.example.jwtapp.repository;

import com.example.jwtapp.entity.Profile;
import com.example.jwtapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<Profile,Long> {

    Optional<Profile> findByUser(User user);

}