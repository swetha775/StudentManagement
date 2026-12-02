package com.OwnProject.StudentManagement.Repository;

import com.OwnProject.StudentManagement.Entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Students , Integer> {

    List<Students> findByNameContainingIgnoreCase(String s);
}
