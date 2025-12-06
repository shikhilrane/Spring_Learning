package beans;

public class Student {
    private String name;
    private int rollNo;
    private Address address;
    private Subjects subjects;

    public Student(String name, int rollNo, Address address, Subjects subjects) {
        this.name = name;
        this.rollNo = rollNo;
        this.address = address;
        this.subjects = subjects;
    }

    public void display(){
        System.out.println("Name of the Student : " + name);
        System.out.println("Roll number of the Student : " + rollNo);
        System.out.println("Address of the Student : " + address);
        System.out.println("Subjects of the Student : " + subjects);
    }
}

// Only setter methods are important here