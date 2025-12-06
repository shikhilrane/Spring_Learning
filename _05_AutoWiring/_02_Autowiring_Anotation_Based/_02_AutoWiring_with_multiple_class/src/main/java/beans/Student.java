package beans;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
    private String name;
    private int rollNo;
    @Autowired                      // Automatic DI applied here
    private Address address;
    @Autowired                      // Automatic DI applied here
    private Subjects subjects;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void display(){
        System.out.println("Name of the Student : " + name);
        System.out.println("Roll number of the Student : " + rollNo);
        System.out.println("Address of the Student : " + address);
        System.out.println("Subjects of the Student : " + subjects);
    }
}

// Only setter methods are important here