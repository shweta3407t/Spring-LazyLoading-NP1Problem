package com.example.SpringLazyInitialization.service;


import com.example.SpringLazyInitialization.entity.Department;
import com.example.SpringLazyInitialization.entity.Profile;
import com.example.SpringLazyInitialization.entity.Student;
import com.example.SpringLazyInitialization.repository.DepartmentRepository;
import com.example.SpringLazyInitialization.repository.ProfileRepository;
import com.example.SpringLazyInitialization.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
     private  StudentRepository studentRepository;


    @Autowired
    private  DepartmentRepository departmentRepository;

    @Autowired
    private ProfileRepository profileRepository;


    //save student cith existing department and profile
    @Transactional
    public  void  saveStudent(Student student , Long departmentId , Long profileId){
        Department department=departmentRepository.getDepartmentById(departmentId);

        Profile profile=profileRepository.getProfileById(profileId);

        student.setDepartment(department);


        studentRepository.saveStudent(student);
    }



    // save student with Department and  aProfile

    @Transactional
    public  void  saveStudentWithDepartmentProfile(Student studentRequest , String departmentName , String profileBio ){
        Profile profile=new Profile();
        profile.setBio(profileBio);
        profileRepository.saveProfile(profile);

        Department department=new Department();
        department.setName(departmentName);
        departmentRepository.saveDepartment(department);


        Student student=new Student();
        student.setName(studentRequest.getName());
        student.setDepartment(department);
        student.setProfile(profile);
        studentRepository.saveStudent(student);
    }






    @Transactional
    public  void  deleteStudent(Long id){
        Student student=studentRepository.getStudentById(id);

        studentRepository.deleteStudent(student);
    }



    @Transactional
    public  Student getStudentById(Long id){

        //to remove lazilyInitializer line from response

        Student student=studentRepository.getStudentById(id);
        System.out.println("Lazily fetched Student ");

        Department department=student.getDepartment();
        System.out.println("Lazily fetched Department ");

        Profile profile=student.getProfile();
        System.out.println("Lazily fetched Profile ");


        return   student;
    }


    @Transactional
    public  List<Student> getAllStudent(){
        return  studentRepository.getAllStudent();
    }


    @Transactional
    public void  updateStudent(Student studentRequest , Long id){
        Student student =studentRepository.getStudentById(id);

         student.setName(studentRequest.getName());
         student.setDepartment(studentRequest.getDepartment());

    }



}
