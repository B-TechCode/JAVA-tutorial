import student.Fulltime.Btech.Student;

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.storeDetails("Aakash", 21, 'M');
        s.displayDetails();
    }
}