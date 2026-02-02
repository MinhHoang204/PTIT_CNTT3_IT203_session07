package bai1;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("SV001", "An");
        Student s2 = new Student("SV002", "Bình");
        Student s3 = new Student("SV003", "Chi");

        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        Student.displayTotalStudent();
    }
}