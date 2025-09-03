import java.util.Scanner;

class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private static int soLuongSV = 0; // biến tĩnh đếm số sinh viên

    // Constructor không tham số
    public SinhVien() {
        soLuongSV++;
    }

    // Constructor có tham số
    public SinhVien(String maSV, String hoTen, int tuoi) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        soLuongSV++;
    }

    // Phương thức nhập thông tin sinh viên
    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã sinh viên: ");
        this.maSV = sc.nextLine();
        System.out.print("Nhập họ tên: ");
        this.hoTen = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        this.tuoi = sc.nextInt();
    }

    // Phương thức hiển thị thông tin sinh viên
    public void hienThiThongTin() {
        System.out.println("Mã SV: " + maSV + ", Họ tên: " + hoTen + ", Tuổi: " + tuoi);
    }

    // Phương thức tĩnh hiển thị tổng số sinh viên
    public static void hienThiTongSoSV() {
        System.out.println("Tổng số sinh viên đã tạo: " + soLuongSV);
    }
}

public class bài2 {
    public static void main(String[] args) {
        // Cách 1: Dùng constructor có tham số
        SinhVien sv1 = new SinhVien("SV001", "Nguyen Van A", 20);
        SinhVien sv2 = new SinhVien("SV002", "Tran Thi B", 21);

        // Cách 2: Dùng constructor không tham số + nhập
        SinhVien sv3 = new SinhVien();
        sv3.nhapThongTin();

        // Hiển thị thông tin từng sinh viên
        System.out.println("\nDanh sách sinh viên:");
        sv1.hienThiThongTin();
        sv2.hienThiThongTin();
        sv3.hienThiThongTin();

        // Hiển thị tổng số sinh viên
        SinhVien.hienThiTongSoSV();
    }
}
