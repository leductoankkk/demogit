package baitap;
import java.util.Scanner;
public class baitap4 {
String ten;
double diemToan;
double diemHoa;
public baitap4(String ten, double diemToan, double diemHoa) {
    this.ten = ten;
    this.diemToan = diemToan;
    this.diemHoa = diemHoa;
}
public double tinhDiemTB() {
    return (this.diemToan + this.diemHoa) / 2;
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap ten sinh vien: ");
    String ten = sc.nextLine();
    System.out.print("Nhap diem Toan: ");
    double diemToan = sc.nextDouble();
    System.out.print("Nhap diem Hoa: ");
    double diemHoa = sc.nextDouble();
    baitap4 sv = new baitap4(ten, diemToan, diemHoa);
    System.out.println("Diem trung binh cua sinh vien " + sv.ten + " la: " + sv.tinhDiemTB());
}
}