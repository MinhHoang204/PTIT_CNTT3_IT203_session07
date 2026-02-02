package bai2;

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}

public class Bai2 {
    public static void main(String[] args) {

        int a = 10;
        int b = a;   // sao chép GIÁ TRỊ

        b = 20;

        System.out.println("Biến nguyên thủy:");
        System.out.println("a = " + a); // ?
        System.out.println("b = " + b); // ?


        Student s1 = new Student("An");
        Student s2 = s1;   // sao chép ĐỊA CHỈ

        s2.name = "Bình";

        System.out.println("\nBiến tham chiếu:");
        System.out.println("s1.name = " + s1.name); // ?
        System.out.println("s2.name = " + s2.name); // ?
    }
}
