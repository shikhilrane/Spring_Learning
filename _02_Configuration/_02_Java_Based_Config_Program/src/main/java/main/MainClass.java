package main;

import beans.Students;
import config.SpringConfigFile;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainClass {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);

//        Students std1 = (Students) context.getBean("stdid1");         // Bean name not provided we can use this directly by giving method name
//        std1.display();

//        Students std2 = context.getBean(Students.class);              // directly calling student class
//        std2.display();

        Students std3 = (Students) context.getBean("studentBean1");  // calling by name of bean
        std3.display();

        Students std4 = (Students) context.getBean("studentBean2");  // calling multiple by name of bean
        std4.display();

    }
}

/*
    1. Students std3 = to get properties from bean class (bean class)
    2. context = data from this referred class (config class)
    3. .getBean() = method of ApplicationContext that injects data from given bean in the properties of bean class
*/