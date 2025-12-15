package com.student_management.student_management.repositories;

import com.student_management.student_management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Student_Repo extends JpaRepository<Student,Integer> {

}
