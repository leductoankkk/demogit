package baitap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class arraylist5 {
    static ArrayList<String> List = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        menu();
    }
    public static void menu() {
        int chon;
        do{
            System.out.println("1.Nhap danh sach va ho ten");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat danh sach");
            System.out.println("5. Tim va xoa ho ten nhap tu ban phim");
            System.out.println("6. Ket thuc");
            System.out.print("Chon chuc nang (1-6): ");
            chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    nhap();
                    break;
                case 2:
                    xuat();
                    break;
                case 3:
                    ngaunhien();
                    break;
                case 4:
                    sapxep();
                    break;
                case 5:
                    xoa();
                    break;
                case 6:
                    System.out.println("Da ket thuc chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai!");
        }
    } while (chon !=6);
}
public static void nhap() {
    System.out.println("Nhap so luong nguoi can them: ");
    int n = sc.nextInt();
    sc.nextLine();
    for (int i=0; i<n; i++) {
        System.out.print("Nhap ho va ten thu " + (i + 1) + ": ");
            String hoTen = sc.nextLine();
            List.add(hoTen);
    }
}
public static void xuat() {
        if (List.isEmpty()) {
            System.out.println("Danh sach dang trong!");
            return;
        }
        System.out.println("Danh sach ho va ten:");
        for (String hoTen : List) {
            System.out.println("- " + hoTen);
        }
    }

    public static void ngaunhien() {
        if (List.isEmpty()) {
            System.out.println("Danh sach dang trong!");
            return;
        }
        Collections.shuffle(List);
        System.out.println("Danh sach sau khi xao tron ngau nhien:");
        xuat();
    }

    public static void sapxep() {
        if (List.isEmpty()) {
            System.out.println("Danh sach dang trong!");
            return;
        }
        Collections.sort(List);
        Collections.reverse(List);
        System.out.println("Danh sach sau khi sap xep giam dan:");
        xuat();
    }

    public static void xoa() {
        if (List.isEmpty()) {
            System.out.println("Danh sach dang trong!");
            return;
        }
        System.out.print("Nhap ho ten can tim va xoa: ");
        String tenCanXoa = sc.nextLine();
    } 
}
