package baitap;
import java.util.*;
public class arraylist1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println("Nhap so luong phan tu n: ");
        int n = sc.nextInt();
        for (int i=0; i<n; i++) {
            System.out.println("Nhap phan tu thu "+(i+1)+":");
            int x = sc.nextInt();
            list.add(x);
        }
        System.out.println("Danh sach vua nhap: "+list);
        System.out.println("So luong phan tu trong danh sach: "+list.size());
    }
}
