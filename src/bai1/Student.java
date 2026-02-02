package bai1;

public class Student {

    // 🔹 Biến instance (mỗi sinh viên có riêng)
    private String id;
    private String name;

    // 🔹 Biến static (dùng chung cho cả lớp)
    private static int totalStudent = 0;

    // 🔹 Constructor
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        totalStudent++; // mỗi lần tạo sinh viên -> tăng 1
    }

    // 🔹 Hiển thị thông tin 1 sinh viên
    public void displayInfo() {
        System.out.println("Mã SV: " + id + ", Tên SV: " + name);
    }

    // 🔹 Hiển thị tổng số sinh viên (static method)
    public static void displayTotalStudent() {
        System.out.println("Tổng số sinh viên đã tạo: " + totalStudent);
    }
}
