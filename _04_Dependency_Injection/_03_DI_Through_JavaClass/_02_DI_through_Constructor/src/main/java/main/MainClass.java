package main;

import beans.Student;
import config.SpringConfigFile;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainClass {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);

        Student std = (Student) context.getBean("inWhichInjected");
        std.display();
    }
}


// Student std ->  context -> SpringConfigFile.class (inWhichInjected (toBeInjected)) + Student (Address)
// Bean object will be created with values and that bean will be injected in std