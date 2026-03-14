import java.util.Scanner;
import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SanPham> dsSanPham = new ArrayList<>();

        System.out.print("Nhập số lượng sản phẩm: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Nhập thông tin cho sản phẩm thứ " + (i + 1) + ":");
            SanPham sp = new SanPham();
            sp.nhapSanPham();
            dsSanPham.add(sp);
        }


        System.out.println("\n--- DANH SÁCH SẢN PHẨM ---");
        for (SanPham sp : dsSanPham) {
            sp.xuatSanPham();
        }

        if (!dsSanPham.isEmpty()) {
            SanPham maxPriceSP = dsSanPham.get(0);
            for (SanPham sp : dsSanPham) {
                if (sp.getGia() > maxPriceSP.getGia()) {
                    maxPriceSP = sp;
                }
            }
            System.out.println("\n--- SẢN PHẨM CÓ GIÁ CAO NHẤT ---");
            maxPriceSP.xuatSanPham();
        } else {
            System.out.println("\nDanh sách trống.");
        }
        
        sc.close();
    }
}
