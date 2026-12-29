package com.example.JdbcTemplate.NamedParameterjdbcTemplate;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public StudentRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate){
        this.namedParameterJdbcTemplate=namedParameterJdbcTemplate;
    }

    public List<Student> findAll(){

        String sql = "SELECT * FROM Student;";

        return namedParameterJdbcTemplate.query(sql,new MapSqlParameterSource(),(rs,rowNum)->{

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
        String sql = "SELECT * FROM Student WHERE id=:id;";

        MapSqlParameterSource mapSqlParameterSource = new MapSqlParameterSource();
        mapSqlParameterSource.addValue("id",id);


                try {
                     return namedParameterJdbcTemplate.queryForObject(sql, mapSqlParameterSource, (rs, rowNum) -> {
                        Student student = new Student();

                        student.setId(rs.getLong("id"));
                        student.setName(rs.getString("name"));
                        student.setDepartment(rs.getString("department"));
                        student.setEmail(rs.getString("email"));
                        student.setMarks(rs.getDouble("marks"));

                        return student;
                    });
                }catch (EmptyResultDataAccessException e){
                    return null;
                }
    }

    public int save(Student student){
        String sql = "INSERT INTO Student( name, email, department, marks) VALUES(:name,:email,:dept,:marks);";

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("name",student.getName())
                .addValue("dept",student.getDepartment())
                .addValue("email",student.getEmail())
                .addValue("marks",student.getMarks());

        return namedParameterJdbcTemplate.update(sql,params);

    }

    public int updateStudent(Long id, String department, double marks){
        String sql = "UPDATE Student SET department = :dept, marks = :marks WHERE id = :id;";

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("dept",department)
                .addValue("id",id)
                .addValue("marks",marks);

        return namedParameterJdbcTemplate.update(sql,params);
    }

    public int deleteStudent(Long id){
        String sql = "DELETE FROM Student WHERE id = :id;";

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id",id);

        return namedParameterJdbcTemplate.update(sql,params);
    }


}
