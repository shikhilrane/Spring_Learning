package main;

import beans.Student;
import config.SpringConfigFile;
import mappers.StudentRowMapper;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);

        NamedParameterJdbcTemplate npJdbcTemplate = context.getBean(NamedParameterJdbcTemplate.class);

//        // ----------------------------------------------------------------  Insert Operation ----------------------------------------------------------------
//        Map<String, Object> map = new HashMap<>();
//        map.put("key_rollNo", 5);
//        map.put("key_name", "E");
//        map.put("key_marks", 97.53);
//        String insert_sql_query = "INSERT INTO student VALUES (:key_rollNo, :key_name, :key_marks)";
//        int count = npJdbcTemplate.update(insert_sql_query, map);
//        if (count>0){
//            System.out.println("Insertion Success");
//        }else {
//            System.out.println("Insertion Failed");
//        }

//        // ----------------------------------------------------------------  Update Operation ----------------------------------------------------------------
//        Map<String, Object> map1 = new HashMap<>();
//        map1.put("key_rollNo", 5);
//        map1.put("key_marks", 96.53);
//        String update_sql_query = "Update student SET std_marks=:key_marks Where std_rollNo=:key_rollNo";
//        int count1 = npJdbcTemplate.update(update_sql_query, map1);
//        if (count1>0){
//            System.out.println("Update Success");
//        }else {
//            System.out.println("Update Failed");
//        }

//        // ----------------------------------------------------------------  Delete Operation ----------------------------------------------------------------
//        Map<String, Object> map2 = new HashMap<>();
//        map2.put("rollNo", 5);
//        String delete_sql_query = "DELETE FROM student WHERE std_rollNo=:rollNo";
//        int count2 = npJdbcTemplate.update(delete_sql_query,map2);
//        if (count2>0){
//            System.out.println("Deletion Success");
//        }else {
//            System.out.println("Deletion Failed");
//        }

//        // ----------------------------------------------------------------  Select Operation ----------------------------------------------------------------
//        // to view all data
//        String select_sql_query = "SELECT * FROM Student";
//        List<Student> std_list =  npJdbcTemplate.query(select_sql_query, new StudentRowMapper());
//        for (Student std : std_list){
//            System.out.println("Roll Number : " + std.getRollNo());
//            System.out.println("Name : " + std.getName());
//            System.out.println("Marks : " + std.getMarks());
//            System.out.println();
//        }

//        // ----------------------------------------------------------------  Select Operation 2 ----------------------------------------------------------------
//        // to view specific rows
//        Map<String, Object> map3 = new HashMap<>();
//        map3.put("rollNos", Arrays.asList(1, 3));
//
//        String select_sql_query = "SELECT * FROM Student WHERE std_rollNo IN (:rollNos)";
//        List<Student> std_list = npJdbcTemplate.query(select_sql_query, map3, new StudentRowMapper());
//
//        for (Student std : std_list) {
//            System.out.println("Roll Number : " + std.getRollNo());
//            System.out.println("Name : " + std.getName());
//            System.out.println("Marks : " + std.getMarks());
//            System.out.println();
//        }

        // ----------------------------------------------------------------  Select Operation 3 ----------------------------------------------------------------
        // to view just one row
        Map<String, Object> map4 = new HashMap<>();
        map4.put("rollNo", 4);
        String select_sql_query1 = "SELECT * FROM Student WHERE std_rollNo=:rollNo";
        Student std =  npJdbcTemplate.queryForObject(select_sql_query1, map4, new StudentRowMapper());
        System.out.println("Roll Number : " + std.getRollNo());
        System.out.println("Name : " + std.getName());
        System.out.println("Marks : " + std.getMarks());



    }
}