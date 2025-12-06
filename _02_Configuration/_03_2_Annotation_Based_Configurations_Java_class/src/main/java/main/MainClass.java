package main;

import beans.Student;
import config.SpringConfigFile;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainClass {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);

        Student std1 = (Student) context.getBean("student");
        std1.display();
    }
}

// applicationContext -> SpringConfigFile (Component Scanning in base package) -> Student (Creating bean object of Student and push value in field and then display)