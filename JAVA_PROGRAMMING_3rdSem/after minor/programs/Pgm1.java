import java.io.*;

class Student implements Serializable {
    int roll;
    String name;
    int marks;

    Student(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }
}

public class Pgm1 {
    public static void main(String[] args) throws Exception {
        // Serialize
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.ser"));
        out.writeObject(new Student(1, "Amit", 85));
        out.close();

        // Deserialize
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.ser"));
        Student s = (Student) in.readObject();
        in.close();

        System.out.println("Roll No: " + s.roll);
        System.out.println("Name   : " + s.name);
        System.out.println("Marks  : " + s.marks);
    }
}
