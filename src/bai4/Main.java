package bai4;

public class Main {
    public static void main(String[] args) {

        ClassRoom s1 = new ClassRoom("An");
        ClassRoom s2 = new ClassRoom("Bình");
        ClassRoom s3 = new ClassRoom("Chi");

        s1.payFund(100000);
        s2.payFund(150000);
        s3.payFund(200000);

        ClassRoom.showClassFund();
    }
}
