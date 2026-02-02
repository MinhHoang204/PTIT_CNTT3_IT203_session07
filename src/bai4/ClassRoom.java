package bai4;

public class ClassRoom {

    //  Biến static: quỹ chung của lớp
    private static double classFund = 0;

    //  Biến instance: tên sinh viên
    private String studentName;

    //  Constructor
    public ClassRoom(String studentName) {
        this.studentName = studentName;
    }

    //  Đóng tiền vào quỹ lớp
    public void payFund(double amount) {
        if (amount > 0) {
            classFund += amount;
            System.out.println(studentName + " đã đóng " + amount + " vào quỹ lớp.");
        }
    }

    //  Xem tổng quỹ lớp
    public static void showClassFund() {
        System.out.println("👉 Tổng quỹ lớp hiện tại: " + classFund);
    }
}
