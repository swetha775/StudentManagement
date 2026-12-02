package com.OwnProject.StudentManagement.Service;

import com.OwnProject.StudentManagement.Entity.Students;
import com.OwnProject.StudentManagement.Exception.StudentNotFoundException;
import com.OwnProject.StudentManagement.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Students saveStudent(Students students) {
        return studentRepository.save(students);
    }

    public Students getStudent(int id) {
        return studentRepository.findById(id)
                .orElseThrow(()-> new StudentNotFoundException("Id Not Found"));
    }

    public List<Students> getAllStudent() {
        return studentRepository.findAll();
    }

    public void deleteById(int id) {
        studentRepository.deleteById(id);
    }

    public Students updateById(int id, Students newResource) {

        Optional<Students> optionalStudents = studentRepository.findById(id);

        if(optionalStudents.isPresent()){

            Students exist = optionalStudents.get();

            exist.setName(newResource.getName());
            exist.setEmail(newResource.getEmail());
            exist.setDepartment(newResource.getDepartment());
            exist.setAge(newResource.getAge());
            return studentRepository.save(exist);
        }
        return studentRepository.save(newResource);
    }

    public Students specificUpdate(int id , Students newResource){
        Students exitResourse = studentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Not Found"));

        exitResourse.setDepartment(newResource.getDepartment());
        return studentRepository.save(exitResourse);
    }

    public List<Students> findByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
}

