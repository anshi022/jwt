package com.example.jwtapp.service;

import com.example.jwtapp.dto.ProfileRequest;
import com.example.jwtapp.entity.Profile;
import com.example.jwtapp.entity.User;
import com.example.jwtapp.repository.ProfileRepository;
import com.example.jwtapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    @Autowired
    ProfileRepository profileRepository;

    @Autowired
    UserRepository userRepository;

    public Profile createProfile(ProfileRequest req, String email){

        User user = userRepository.findByEmail(email).get();

        Profile profile = new Profile();

        profile.setBranch(req.getBranch());
        profile.setDepartment(req.getDepartment());
        profile.setRollno(req.getRollno());
        profile.setUser(user);

        return profileRepository.save(profile);

    }

}