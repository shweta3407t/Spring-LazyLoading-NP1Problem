package com.example.SpringLazyInitialization.controller;

import com.example.SpringLazyInitialization.entity.Department;
import com.example.SpringLazyInitialization.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;



    @PostMapping
    public  ResponseEntity<String> saveDepart (@RequestBody Department department){
        departmentService.saveDepartment(department);

        return  ResponseEntity.ok("DONE");
    }


    @PostMapping("/{studentName}")
    public  ResponseEntity<String> saveDepartmentWithStudent(@RequestBody Department department , @PathVariable String studentName){
        departmentService.saveDepartmentWithStudent(department , studentName);

        return  ResponseEntity.ok("DONE");
    }





    //get
    @GetMapping("/{id}")
    public  ResponseEntity<Department> getStudentById(@PathVariable Long id){

        Department department= departmentService.getDepartmentById(id);

        return  ResponseEntity.ok(department);
    }

    @GetMapping
    public  ResponseEntity<List<Department>> getAllDepartment( ){

        List<Department> departments=  departmentService.getAllDepartment();

        return  ResponseEntity.ok(departments);
    }

    //update
    @PutMapping("/{id}")
    public  ResponseEntity<String> updateStudent(@RequestBody Department  department , @PathVariable Long id){

        departmentService.updateDepartment(department, id); ;

        return  ResponseEntity.ok("DONE");
    }



    //delete
    @DeleteMapping("/{id}")
    public  ResponseEntity<String> deleteStudent(@PathVariable Long id ){

        departmentService.deleteDepartment(id);

        return  ResponseEntity.ok("DONE");
    }

}
