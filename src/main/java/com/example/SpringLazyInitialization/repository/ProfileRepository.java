package com.example.SpringLazyInitialization.repository;

import com.example.SpringLazyInitialization.entity.Profile;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProfileRepository {

    @PersistenceContext
    private EntityManager entityManager;


    public  void  saveProfile(Profile profile){
        entityManager.persist(profile);
    }

    public  Profile getProfileById(Long id){
        return  entityManager.find(Profile.class,id);
    }


    public List<Profile> getAllProfile(){
        return  entityManager.createQuery("FROM Prfile" , Profile.class).getResultList();
    }

    public  void   deleteProfile(Profile profile){
        entityManager.remove(profile);
    }
}
