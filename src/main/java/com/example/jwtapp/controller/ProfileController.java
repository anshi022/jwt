package com.example.jwtapp.controller;

import com.example.jwtapp.dto.ProfileRequest;
import com.example.jwtapp.entity.Profile;
import com.example.jwtapp.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    ProfileService profileService;

    @PostMapping
    public Profile create(@RequestBody ProfileRequest req,
                          Principal principal){

        return profileService.createProfile(req,principal.getName());

    }

}