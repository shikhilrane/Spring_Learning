package main;

import beans.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {
    public static void main(String[] args) {
        String config_location = "/applicationContext.xml";
        ApplicationContext context = new ClassPathXmlApplicationContext(config_location);

        Student std1 = (Student) context.getBean("student");
        std1.display();
    }
}
