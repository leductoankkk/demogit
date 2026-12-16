package baitap;
import java.util.Scanner;
public class baitap9 {
 private String tenSp;
 private double donGia;
 private double giamGia;
  public baitap9(String tenSp, double donGia, double giamGia) {
    this.tenSp = tenSp;
    this.donGia = donGia;
    this.giamGia = giamGia;
  }
  public baitap9(String tenSp, double donGia) {
    this (tenSp, donGia, 0);
  }
    public String gettenSp() {
        return this.tenSp;
    }
    public void settenSp(String tenSp) {
        this.tenSp = tenSp;
    }
    public void setdonGia(double donGia) {
        this.donGia = donGia;
    }
    public double getgiamGia() {
        return this.giamGia;
    }
    public void setgiamGia(double giamGia) {
        this.giamGia = giamGia;
    }
    private double getThueNhapKhau() {
        return this.donGia * 0.1;
    }
    public void xuat() {
        System.out.println("Ten san pham: " + this.tenSp);
        System.out.println("Don gia: " + this.donGia);
        System.out.println("Giam gia: " + this.giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }
    public static void main(String[] args) {
        baitap9 sp = new baitap9("Chuot khong giay", 120000);
        sp.setgiamGia(70000);
        sp.xuat();
    }
}
