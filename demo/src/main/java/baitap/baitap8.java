package baitap;
import java.util.Scanner;
public class baitap8 {
public String sanPham;
public double donGia;
public double giamGia;

public baitap8(String sanPham, double donGia, double giamGia) {
    this.sanPham = sanPham;
    this.donGia = donGia;
    this.giamGia = giamGia;
}
public baitap8(String sanPham, double donGia) {
    this.sanPham = sanPham;
    this.donGia = donGia;
    this.giamGia = 0;
}
private double getThueNhapKhau() {
    return this.donGia * 0.1;
}
public void xuat() {
    System.out.println("Ten san pham: " + this.sanPham);
    System.out.println("Don gia: " + this.donGia);
    System.out.println("Giam gia: " + this.giamGia);
    System.out.println("Thue nhap khau: " + getThueNhapKhau());
}
public static void main(String[] args) {
    baitap8 sp1 = new baitap8("Laptop Gaming", 15000000, 1000000);
    baitap8 sp2 = new baitap8("Ban phim gaming", 700000);
    sp1.xuat();
    sp2.xuat();
}
}
