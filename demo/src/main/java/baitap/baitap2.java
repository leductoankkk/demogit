package baitap;
import java.util.Scanner;
public class baitap2 {
String hoTen;
String cccd;
public baitap2() {
    this.hoTen ="";
    this.cccd ="";
}
public baitap2(String hoTen, String cccd) {
    this.hoTen = hoTen;
    this.cccd = cccd;
}
public void nhapThongTin() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap ho ten: ");
    this.hoTen = sc.nextLine();
    System.out.print("Nhap CCCD: ");
    this.cccd = sc.nextLine();
}
public void xuatThongTin() {
    System.out.println("Ho ten: " + this.hoTen + ", CCCD: " + this.cccd);
}
public static void main(String[] args) {
    baitap2 bt2 = new baitap2();
    bt2.nhapThongTin();
    bt2.xuatThongTin();
}
}