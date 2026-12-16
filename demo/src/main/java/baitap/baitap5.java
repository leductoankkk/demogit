package baitap;
import java.util.Scanner;
public class baitap5 {
int Dai;
int Rong;
public baitap5() {
    this.Dai = 0;
    this.Rong = 0;
}
public baitap5(int Dai, int Rong) {
    this.Dai = Dai;
    this.Rong = Rong;
}
public void nhap_hcn() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap chieu dai: ");
    this.Dai = sc.nextInt();
    System.out.print("Nhap chieu rong: ");
    this.Rong = sc.nextInt();
}
public int dien_tich() {
    return this.Dai * this.Rong;
}
public void isSquare() {
    if (this.Dai == this.Rong) {
        System.out.println("Hinh chu nhat nay la hinh vuong.");
    } else {
        System.out.println("Hinh chu nhat nay khong phai la hinh vuong.");
    }
}
    public static void main(String[] args) {
        baitap5 bt = new baitap5();
        bt.nhap_hcn();
        System.out.println("Dien tich hinh chu nhat: " + bt.dien_tich());
        bt.isSquare();
}
}
