package com.nobitha.SpringJDBCExample.repo;

import com.nobitha.SpringJDBCExample.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {

    private JdbcTemplate jdbc;

    public List<Student> findAll() {

        String sql = "select * from student";

        RowMapper<Student> mapper = new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {

                Student s = new Student();
                s.setRollNum(rs.getInt("roll_no"));
                s.setName(rs.getString("name"));
                s.setMarks(rs.getInt("marks"));

                return s;
            }
        };

        // using lambda expression becoz RowMapper is a Functional Interface
//        RowMapper<Student> mapper = (rs, rowNum) -> {
//            Student s = new Student();
//            s.setRollNum(rs.getInt("roll_no"));
//            s.setName(rs.getString("name"));
//            s.setMarks(rs.getInt("marks"));
//
//            return s;
//
//        };
        return jdbc.query(sql, mapper);
    }


      public void save(Student s){
        System.out.println("StudentRepo.save() method is called.."+"\n"+"Data is added");
        String sql = "insert into student(roll_no, name, marks) values (?, ?, ?)";

        int rows = jdbc.update(sql, s.getRollNum(), s.getName(), s.getMarks());
        System.out.println(rows + " effected");

    }
    public JdbcTemplate getJdbc() {
        return jdbc;
    }
    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }
}
