package baitap;
public class baitap1 {
int x;
int y;
public baitap1() {
    this.x=0;
    this.y=0;
}
public void khoi_gan(int a, int b) {
    this.x = a;
    this.y = b;
}
public void di_chuyen(int dx, int dy) {
    this.x += dx;
    this.y +=dy;
}
public void hienThi() {
    System.out.println("Toa do: ");
    System.out.println("(x, y) = ("+x+", "+y+")\n");
}
public static void main(String[] args) {
    baitap1 p1 = new baitap1();
    p1.hienThi();
    p1.khoi_gan(3, 5);
    p1.hienThi();
    p1.di_chuyen(2, 5);
    p1.hienThi();
    System.out.println("\n");
}
}