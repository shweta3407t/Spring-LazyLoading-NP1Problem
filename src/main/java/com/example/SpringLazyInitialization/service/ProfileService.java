package com.example.SpringLazyInitialization.service;

import com.example.SpringLazyInitialization.entity.Department;
import com.example.SpringLazyInitialization.entity.Profile;
import com.example.SpringLazyInitialization.repository.ProfileRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;


    @Transactional
    public  void  saveProfile(Profile profile){
        profileRepository.saveProfile(profile);
    }


    @Transactional
    public List<Profile> getAllProfile(){
        return profileRepository.getAllProfile();
    }


    @Transactional
    public  void  updateProfile(Profile profileRequest ,Long id){
        Profile profile=profileRepository.getProfileById(id);

         profile.setBio(profileRequest.getBio());

    }


    @Transactional
    public  void  deleteProfile(Long id){
        Profile profile=profileRepository. getProfileById(id);

        profileRepository.deleteProfile(profile);
    }

}
