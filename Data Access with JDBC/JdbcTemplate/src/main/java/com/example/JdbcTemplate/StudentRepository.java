package com.example.JdbcTemplate;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

//@Repository
public class StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Student> findAll(){
        String sql = "SELECT * FROM Student;";


        return jdbcTemplate.query(sql,(rs, rowNum) ->{

            Student student = new Student();
            student.setId(rs.getLong("id"));
            student.setName(rs.getString("name"));
            student.setDepartment(rs.getString("department"));
            student.setEmail(rs.getString("email"));
            student.setMarks(rs.getDouble("marks"));

            return student;

        });
    }

    public Student findById(Long id){

        String sql = "SELECT * FROM Student WHERE id=?";
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                Student student = new Student();

                student.setId(rs.getLong("id"));
                student.setName(rs.getString("name"));
                student.setDepartment(rs.getString("department"));
                student.setEmail(rs.getString("email"));
                student.setMarks(rs.getDouble("marks"));

                return student;
            }, id);

        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public int save(Student student){
        String sql = "INSERT INTO Student(id, name, email, department, marks) VALUES(?,?,?,?,?);";

        return jdbcTemplate.update(sql,
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getDepartment(),
                student.getMarks());
    }

    public int updateStudent(Long id, String department, double marks){

        String sql = "UPDATE Student SET department = ?, marks = ? WHERE id = ?;";
        return jdbcTemplate.update(sql, department, marks, id);
    }

    public int deleteStudent(Long id){

        String sql = "DELETE FROM Student WHERE id = ?;";

        return jdbcTemplate.update(sql,id);
    }
}
