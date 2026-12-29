
package com.example.JdbcTemplate;

import com.example.JdbcTemplate.NamedParameterjdbcTemplate.Student;
import com.example.JdbcTemplate.NamedParameterjdbcTemplate.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentRunner implements CommandLineRunner {

    private final StudentRepository studentRepository;

    public StudentRunner(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("===== ALL STUDENTS =====");

        List<Student> students = studentRepository.findAll();

        for (Student student : students) {
            System.out.println(student.getId() + " | "
                    + student.getName() + " | "
                    + student.getEmail() + " | "
                    + student.getDepartment() + " | "
                    + student.getMarks());
        }
    }
}
