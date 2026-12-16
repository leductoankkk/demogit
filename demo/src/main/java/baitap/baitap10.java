package baitap;
import java.util.Scanner;
public class baitap10 {
private String maSinhVien;
private String hoTen;
private int tuoi;
private double diemTrungBinh;
public baitap10() {
}
public baitap10(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
    this.maSinhVien = maSinhVien;
    this.hoTen = hoTen;
    this.tuoi = tuoi;
    this.diemTrungBinh = diemTrungBinh;
}
public String getMaSinhVien() {
    return maSinhVien;
}
public void setMaSinhVien(String maSinhVien) {
    this.maSinhVien = maSinhVien;
}
public String getHoTen() {
    return hoTen;
}
public void setHoTen(String hoTen) {
    this.hoTen = hoTen;
}
public int getTuoi() {
    return tuoi;
}
public void setTuoi(int tuoi) {
    if (tuoi >=18 && tuoi <=100) {
        this.tuoi = tuoi;
    } else {
        System.out.println("Loi: tuoi phai nam trong khoangr 18 den 100.");
    }
}
public String xepLoaiHocLuc() {
    if (this.diemTrungBinh >=8.0) {
        return "Gioi";
    } else if (this.diemTrungBinh >=6.5) {
        return "Kha";
    } else if (this.diemTrungBinh >=5.0) {
        return "Trung binh";
    } else {
        return "Yeu";
    }
}
public void hienThiThongTin() {
    System.out.println("Ma sinh vien: " + this.maSinhVien);
    System.out.println("Ho ten: " + this.hoTen);
    System.out.println("Tuoi: " + this.tuoi);
    System.out.println("Diem trung binh: " + this.diemTrungBinh);
    System.out.println("Xep loai hoc luc: " + xepLoaiHocLuc());
}
public static void main(String[] args) {
    baitap10 sv1 = new baitap10("001", "Nguyen Van A", 18, 7.7);
    sv1.hienThiThongTin();
    baitap10 sv2 = new baitap10();
    sv2.setMaSinhVien("002");
    sv2.setHoTen("Lo VAn A");
    sv2.setTuoi(19);
    sv2.diemTrungBinh = 8.0;
}
}