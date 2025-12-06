package main;

import beans.Student;
import config.SpringConfigFile;
import mappers.StudentRowMapper;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);

        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

//        // ----------------------------------------------------------------  Insert Operation ----------------------------------------------------------------
//        int std_rollNo = 4;
//        String std_name = "D";
//        float std_marks = 99.57f;
//
//        String insert_sql_query = "INSERT INTO student VALUES (?,?,?)";
//        int count = jdbcTemplate.update(insert_sql_query, std_rollNo, std_name,std_marks);
//        if (count>0){
//            System.out.println("Insertion Success");
//        }else {
//            System.out.println("Insertion Failed");
//        }

//        // ----------------------------------------------------------------  Update Operation ----------------------------------------------------------------
//        float std_marks = 95.61f;
//        int std_rollNo = 2;
//        String update_sql_query = "Update student SET std_marks=? Where std_rollNo=?";
//        int count1 = jdbcTemplate.update(update_sql_query, std_marks, std_rollNo);
//        if (count1>0){
//            System.out.println("Update Success");
//        }else {
//            System.out.println("Update Failed");
//        }

//        // ----------------------------------------------------------------  Delete Operation ----------------------------------------------------------------
//        int std_rollNo = 2;
//        String delete_sql_query = "DELETE FROM student WHERE std_rollNo=?";
//        int count2 = jdbcTemplate.update(delete_sql_query, std_rollNo);
//        if (count2>0){
//            System.out.println("Deletion Success");
//        }else {
//            System.out.println("Deletion Failed");
//        }

//        // ----------------------------------------------------------------  Select Operation ----------------------------------------------------------------
//        // to view all data
//        String select_sql_query = "SELECT * FROM Student";
//        List<Student> std_list =  jdbcTemplate.query(select_sql_query, new StudentRowMapper());
//        for (Student std : std_list){
//            System.out.println("Roll Number : " + std.getRollNo());
//            System.out.println("Name : " + std.getName());
//            System.out.println("Marks : " + std.getMarks());
//            System.out.println();
//        }

//        // ----------------------------------------------------------------  Select Operation 2 ----------------------------------------------------------------
//        // to view specific rows
//        String select_sql_query = "SELECT * FROM Student WHERE std_rollNo IN (?, ?)";
//        List<Student> std_list = jdbcTemplate.query(select_sql_query, new StudentRowMapper(), 1, 3);
//
//        for (Student std : std_list) {
//            System.out.println("Roll Number : " + std.getRollNo());
//            System.out.println("Name : " + std.getName());
//            System.out.println("Marks : " + std.getMarks());
//            System.out.println();
//        }

        // ----------------------------------------------------------------  Select Operation 3 ----------------------------------------------------------------
        // to view just one row
        int std_rollNo = 4;
        String select_sql_query1 = "SELECT * FROM Student WHERE std_rollNo=?";
        Student std =  jdbcTemplate.queryForObject(select_sql_query1, new StudentRowMapper(), std_rollNo);
        System.out.println("Roll Number : " + std.getRollNo());
        System.out.println("Name : " + std.getName());
        System.out.println("Marks : " + std.getMarks());



    }
}