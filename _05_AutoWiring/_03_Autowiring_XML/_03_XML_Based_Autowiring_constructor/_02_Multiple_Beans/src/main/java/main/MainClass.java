package main;

import beans.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainClass {
    public static void main(String[] args) {
        String configfile_location = "/applicationContext.xml";
        ApplicationContext context = new ClassPathXmlApplicationContext(configfile_location);

        Student std = (Student) context.getBean("stdId");
        std.display();
    }
}
