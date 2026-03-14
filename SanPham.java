import java.util.Scanner;

public class SanPham {
    private String maSP;
    private String tenSP;
    private double gia;
    private int soLuong;

    public SanPham() {
    }

    public SanPham(String maSP, String tenSP, double gia, int soLuong) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
        this.soLuong = soLuong;
    }

    public void nhapSanPham() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sản phẩm: ");
        maSP = sc.nextLine();
        System.out.print("Nhập tên sản phẩm: ");
        tenSP = sc.nextLine();
        System.out.print("Nhập giá: ");
        gia = sc.nextDouble();
        System.out.print("Nhập số lượng: ");
        soLuong = sc.nextInt();
    }

    public void xuatSanPham() {
        System.out.printf("Mã SP: %s | Tên: %s | Giá: %.2f | Số lượng: %d | Tổng tiền: %.2f\n",
                maSP, tenSP, gia, soLuong, tinhTongTien());
    }

    public double tinhTongTien() {
        return gia * soLuong;
    }

    public String getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public double getGia() { return gia; }
    public int getSoLuong() { return soLuong; }
}
