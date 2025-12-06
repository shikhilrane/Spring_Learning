package config;

import beans.Address;
import beans.Student;
import beans.Subjects;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class SpringConfigFile {
    @Bean (name = "toBeInjected")
    public Address createAddr(){
        Address addr = new Address();
        addr.setHouseNo(22);
        addr.setCity("Hyderabad");
        addr.setPincode(896789);
        return addr;
    }

    @Bean (name = "subjectsToInject")
    public Subjects createSubs(){
        Subjects subs = new Subjects();
        List <String> s = new ArrayList<>();
        s.add("Java");
        s.add("Python");
        s.add("CPP");
        subs.setSubjects(s);
        return subs;
    }

    @Bean (name = "inWhichInjected")
    public Student createStd(){
        Student std = new Student();
        std.setName("SK Rane");
        std.setRollNo(32);
        // std.setAddress(createAddr());    // MANUAL DI
        // std.setSubjects(createSubs());   // MANUAL DI
        return std;
    }
}
