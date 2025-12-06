package config;

import beans.Address;
import beans.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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

    @Bean (name = "inWhichInjected")
    public Student createStd(){
        Student std = new Student();
        std.setName("SK Rane");
        std.setRollNo(32);
        // std.setAddress(createAddr());    // MANUAL DI
        return std;
    }
}
