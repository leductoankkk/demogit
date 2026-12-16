package baitap;
import java.util.Scanner;
public class baitap6 {
public String tenSp;
public double donGia;
public double giamGia;
public double getThueNhapKhau() {
    return this.donGia * 0.1;
}
public void nhap() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap ten san pham: ");
    this.tenSp = sc.nextLine();
    System.out.print("Nhap don gia: ");
    this.donGia = sc.nextDouble();
    System.out.print("Nhap giam gia: ");
    this.giamGia = sc.nextDouble();
}
public void xuat() {
    System.out.println("Ten san pham: " + this.tenSp);
    System.out.println("Don gia: " + this.donGia);
    System.out.println("Giam gia: " + this.giamGia);
    System.out.println("Thue nhap khau: " + getThueNhapKhau());
}
}