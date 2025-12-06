package mappers;

import beans.Student;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRowMapper implements RowMapper<Student> {
    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student std = new Student();
        std.setRollNo(rs.getInt("std_rollNo"));
        std.setName(rs.getString("std_name"));
        std.setMarks(rs.getFloat("std_marks"));
        return std;
    }
}

// RowMapper class -> It is used to map rows of ResultSet
// This is for select operation only