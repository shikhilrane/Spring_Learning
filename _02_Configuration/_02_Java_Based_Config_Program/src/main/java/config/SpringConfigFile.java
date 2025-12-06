package config;

import beans.Students;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfigFile {
    @Bean (name = "studentBean1")
    public Students stdid1(){
        Students std = new Students();
        std.setName("Shikhil");
        std.setRollNo(201);
        std.setEmail("shikhil@gmail.com");
        return std;
    }

    @Bean (name = "studentBean2")
    public Students stdid2(){
        Students std = new Students();
        std.setName("A");
        std.setRollNo(202);
        std.setEmail("a@gmail.com");
        return std;
    }
}
