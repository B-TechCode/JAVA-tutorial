package Studentpackage.student.Fulltime.Btech;

public class Student {
    String name;
    int age;
    char sex;

    public void storeDetails(String name, int age, char sex) {
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    public void displayDetails() {
        System.out.println("Student Details:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Sex: " + sex);
    }
    
}
