package baitap;

import java.util.ArrayList;
import java.util.Scanner;

public class arraylist3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> list = new ArrayList<>();

        System.out.print("Nhap so luong so thuc n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thuc thu " + (i + 1) + ": ");
            double x = sc.nextDouble();
            list.add(x);
        }

        System.out.println("Danh sach vua nhap: " + list);

        double tong = 0;
        for (double x : list) {
            tong += x;
        }

        double trungBinh = (n > 0) ? (tong / n) : 0;
        System.out.println("Tong cac phan tu: " + tong);
        System.out.println("Trung binh cong: " + trungBinh);
    }
}
