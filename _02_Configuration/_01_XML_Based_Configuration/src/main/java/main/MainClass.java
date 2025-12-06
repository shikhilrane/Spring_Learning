package main;

import beans.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {
    public static void main(String[] args) {
        String config_location = "/applicationContext.xml";
        ApplicationContext context = new ClassPathXmlApplicationContext(config_location);

        Student std1 = (Student) context.getBean("stdId");  // context creating object of Student and put values according to name of bean
        std1.display();
    }
}
