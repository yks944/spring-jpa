package com.herenniusyash.spring_jpa;

import com.herenniusyash.spring_jpa.model.Student;
import com.herenniusyash.spring_jpa.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class SpringJpaApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringJpaApplication.class, args);
        StudentRepo studRepo = context.getBean(StudentRepo.class);
        Student s1 = context.getBean(Student.class);
        Student s2 = context.getBean(Student.class);
        Student s3 = context.getBean(Student.class);

        s1.setMarks(95);
        s1.setName("yash");
        s1.setRollNo(1);

        s2.setMarks(95);
        s2.setName("kumar");
        s2.setRollNo(2);

        s3.setMarks(95);
        s3.setName("srivastava");
        s3.setRollNo(3);

//        studRepo.save(s2);
//        studRepo.save(s3);

//        List<Student> studs = studRepo.findAll();
//        System.out.println(studs);

//        Optional<Student> obj = studRepo.findById(104);
//        System.out.println(obj.orElse(new Student())); // if null , then return plain student object

//        System.out.println(studRepo.findByName("Yash"));
//        System.out.println(studRepo.findByMarks(80));
        System.out.println(studRepo.findByMarksGreaterThan(60));
	}

}
