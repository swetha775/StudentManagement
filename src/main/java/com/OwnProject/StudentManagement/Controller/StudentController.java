package com.OwnProject.StudentManagement.Controller;

import com.OwnProject.StudentManagement.Entity.Students;
import com.OwnProject.StudentManagement.Service.StudentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Student APIs",
        description = "Student Management Operations")

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public Students addStudent( @Valid @RequestBody Students students){
        return studentService.saveStudent(students);
    }

    @GetMapping("/get/{id}")
    public Students getById(@PathVariable int id){
        return studentService.getStudent(id);
    }

    @GetMapping("/getAll")
    public List<Students> getAll(){
        return studentService.getAllStudent();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable int id){
        studentService.deleteById(id);
    }

    @PutMapping("/update/{id}")
    public Students updateById(@PathVariable int id , @RequestBody Students students){
        return studentService.updateById(id ,students);
    }

    @PatchMapping("/patch/{id}")
    public Students specificUpdate(@PathVariable int id , @RequestBody Students newResource){
        return studentService.specificUpdate(id,newResource);
    }

    @GetMapping("/findName")
    public List<Students> findByName(@RequestParam String name){
        return studentService.findByName(name);
    }

}
