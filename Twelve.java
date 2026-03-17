class Student {
    int enNo;
    String name;

    Student(int enNo, String name) {
        this.enNo = enNo;
        this.name = name;
    }
}

public class Twelve {
    public static void main(String[] args) {

        Student[] s = {
            new Student(101, "Apple"),
            new Student(102, "Banana"),
            new Student(103, "Chickoo"),
            new Student(104, "Dog"),
            new Student(105, "Name")
        };

        for (int i = 0; i < s.length; i++) {
            System.out.println("Name: " + s[i].name);
        }
    }
}