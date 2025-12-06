package com.herenniusyash.spring_jpa.repo;

import com.herenniusyash.spring_jpa.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

    //query table name should match with java class name
    @Query("select s from Student s where name = ?1")
    List<Student> findByName(String s);

    //it will work only for findBy{property}
    List<Student> findByMarks(int marks);

    @Query("select s from Student s where marks > ?1")
    List<Student> findByMarksGreaterThan(int marks);
}
