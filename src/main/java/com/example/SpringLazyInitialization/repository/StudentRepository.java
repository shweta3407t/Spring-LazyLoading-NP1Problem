package com.example.SpringLazyInitialization.repository;

import com.example.SpringLazyInitialization.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.boot.model.source.spi.AttributePath;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;



    //create
    public  void  saveStudent(Student student){
        entityManager.persist(student);
    }

    //get
    public  Student getStudentById(Long id){
        return  entityManager.find(Student.class , id);
    }

    //getAll

    //here only  when this method will call at that time Department will load Eagerly
    @EntityGraph(attributePaths="Student")
    public List<Student> getAllStudent(){
        return entityManager.createQuery("FROM Student" , Student.class).getResultList();
    }


    //delete
    public  void  deleteStudent(Student student){
        entityManager.remove(student);
    }

}
