package com.example.lombokProblem.Controller;

import com.example.lombokProblem.Model.Student;
import com.example.lombokProblem.Service.ServiceCRUD;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ControllerCRUD {
    @Autowired
    private ServiceCRUD service;
    //get the studentobject List;
    @GetMapping("getStudents")
    public List<Student> getStudent(){
        return service.getStudentList();
    }
//get the particular object
    @GetMapping("/getStudent/{roleno}")
    public Student getStudent(@PathVariable("roleno") int roleno) {

        return service.getParticularStudent(roleno);
    }
//add the student object
    @PostMapping("postStudent")
    public String postStudent(@RequestBody Student student){
        service.postStudent(student);
        return "success";
    }

    //update the particular object
    @PutMapping("putStudent")
    public String putStudent(@RequestBody  Student student){
       return  service.putStudent(student);
    }
    //detele the paricular Student
    @DeleteMapping("/deleteParticularStudent/{rollno}")
    public String deleteStudent(@PathVariable int rollno){
        return service.deleteStudent(rollno);
    }
}
