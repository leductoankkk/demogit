package baitap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class arraylist4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            list.add(sc.nextInt());
        }

        // 1 & 2. Sap xep tang dan va hien thi
        Collections.sort(list);
        System.out.println("Danh sach tang dan: " + list);

        // 3 & 4. Sap xep giam dan va hien thi
        Collections.reverse(list);
        System.out.println("Danh sach giam dan: " + list);
    }
}
