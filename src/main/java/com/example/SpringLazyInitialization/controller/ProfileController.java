package com.example.SpringLazyInitialization.controller;

import com.example.SpringLazyInitialization.entity.Profile;
import com.example.SpringLazyInitialization.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    @Autowired
    private ProfileService profileService;


    @PostMapping
    public ResponseEntity<String> saveProfile(@RequestBody Profile profile){
        profileService.saveProfile(profile);

        return  ResponseEntity.ok("DONE");
    }

}
