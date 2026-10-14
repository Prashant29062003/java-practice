// Immutable Object

public class Demo {
    public static void main(String[] args) {


        College cl = new College("IIT Madras", "Chennai");
        // System.out.println(cl.name);
        // System.out.println(cl.address);

        Student s1 = new Student(23, "Prashant Kumar", cl);
        // System.out.println(s1.getterAge());
        // System.out.println(s1.getterName());
        System.out.println(s1.getCollege().name);

        // This becomes mutable?
        s1.getCollege().name = "IIT Bombay";

        System.out.println(s1.getCollege().name);

        // s1.markAttendence();

        // Teacher t1 = new Teacher();
        // t1.markAttendence();
    }    
}

// (Not purely Immutable)
final class Student {
    private final int age;
    private final String name;
    private final College college;

    Student(int age, String name, College college) {
        this.age = age;
        this.name = name;
        this.college = college;
    }

    // getters
    public int getterAge(){
        return this.age;
    }

    public String getterName(){
        return this.name;
    }

    public College getCollege(){
        return this.college;
    }

    // Not possible as it is immutable
    // void setters (int age, String name) {
    //     this.age = age;
    //     this.name = name;
    // }

    void markAttendence(){
        System.out.println(name + " marked attendence");
    }
}

// The type ECEStudent cannot subclass the final class Student
// class ECEStudent extends Student {
//     @Override 
//     void markAttendence(){
//         System.out.println("ECE Student marked attendence");
//     }
// }


// college class
class College{
    String name;
    String address;

    College(String name, String address) {
        this.name = name;
        this.address = address;
    }
}

// Rules of Immutable Object
// 1. Mark my class as final
// 2. Mark my variables as final & private
// 3. No setters