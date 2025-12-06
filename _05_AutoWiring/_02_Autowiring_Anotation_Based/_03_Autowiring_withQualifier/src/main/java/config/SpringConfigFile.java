package config;

import beans.Address;
import beans.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class SpringConfigFile {
    @Bean (name = "toBeInjected1")
    public Address createAddr1(){
        Address addr = new Address();
        addr.setHouseNo(22);
        addr.setCity("Hyderabad");
        addr.setPincode(896789);
        return addr;
    }

    @Bean (name = "toBeInjected2")
    public Address createAddr2(){
        Address addr = new Address();
        addr.setHouseNo(55);
        addr.setCity("Bengaluru");
        addr.setPincode(676767);
        return addr;
    }

    @Bean (name = "inWhichInjected")
    public Student createStd(){
        Student std = new Student();
        std.setName("SK Rane");
        std.setRollNo(32);
        return std;
    }
}
