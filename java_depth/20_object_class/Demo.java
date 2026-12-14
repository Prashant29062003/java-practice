
// Object Class --> Root class in java

public class Demo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.age = 23;
        s1.name = "Prashant Kumar";

        // as println() internally calls toString()
        System.out.println(s1);

        System.out.println(s1.toString()); // same output


        // equals()
        Student s2 = new Student();
        s2.age = 23;
        s2.name = "Prashant Kumar";

        // System.out.println(s1.equals(s2)); // false for defalut implementation

        // by default it uses == operator
        // System.out.println(s1 == s2); // same result as s1.equals(s2)

        // after overriding equals()
        System.out.println(s1.equals(s2)); // true
    }
}


class Student {
    int age;
    String name;

    @Override 
    public String toString() {
        return (name + " " + age);
    }

    @Override 
    public boolean equals(Object obj) {

        if(this == obj) return true;

        if (obj == null) return false;

        if (obj.getClass() != this.getClass()) return false;

        Student s = (Student)obj;
        return this.age == s.age && this.name == s.name;
    }
}


// Core Methods ===
// toString() --> returns a string representation of the object
// hashCode() --> returns an integer of an object in hexadecimal format
// equals() --> compare 2 objects & returns true/false
// getClass()

// Cloning ===
// clone()

// Garbage Collection
// finalize()

// Threads
// wait()
// notify()
// notifyAll()