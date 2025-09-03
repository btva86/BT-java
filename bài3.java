import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class TaiKhoan {
    private String soTaiKhoan;
    private String tenChuTK;
    private double soDu;
    private static double laiSuatNam = 0.05; // 5% mặc định

    // Constructor
    public TaiKhoan(String soTaiKhoan, String tenChuTK, double soDu) {
        this.soTaiKhoan = soTaiKhoan;
        this.tenChuTK = tenChuTK;
        this.soDu = soDu;
    }

    // Nạp tiền
    public void napTien(double soTien) {
        if (soTien > 0) {
            soDu += soTien;
            System.out.println("Nạp thành công " + soTien + " vào TK " + soTaiKhoan);
        } else {
            System.out.println("Số tiền nạp không hợp lệ!");
        }
    }

    // Rút tiền
    public void rutTien(double soTien) {
        if (soTien > 0 && soTien <= soDu) {
            soDu -= soTien;
            System.out.println("Rút thành công " + soTien + " từ TK " + soTaiKhoan);
        } else {
            System.out.println("Rút tiền thất bại!");
        }
    }

    // Tính lãi một tháng
    public void tinhLaiMotThang() {
        double laiThang = soDu * (laiSuatNam / 12);
        soDu += laiThang;
    }

    // Hiển thị thông tin
    public void hienThi() {
        System.out.printf("Số TK: %s | Chủ TK: %s | Số dư: %.2f\n", soTaiKhoan, tenChuTK, soDu);
    }

    // Getter
    public String getSoTaiKhoan() {
        return soTaiKhoan;
    }

    public double getSoDu() {
        return soDu;
    }

    // Phương thức tĩnh thay đổi lãi suất
    public static void thayDoiLaiSuat(double laiSuatMoi) {
        if (laiSuatMoi > 0) {
            laiSuatNam = laiSuatMoi;
            System.out.println("Lãi suất mới: " + (laiSuatNam * 100) + "%/năm");
        } else {
            System.out.println("Lãi suất không hợp lệ!");
        }
    }

    // Hiển thị lãi suất hiện tại
    public static void hienThiLaiSuat() {
        System.out.println("Lãi suất hiện tại: " + (laiSuatNam * 100) + "%/năm");
    }
}

public class bài3 {
    public static void main(String[] args) {
        ArrayList<TaiKhoan> danhSach = new ArrayList<>();

        // Tạo một số tài khoản
        danhSach.add(new TaiKhoan("001", "Nguyen Van A", 5000));
        danhSach.add(new TaiKhoan("002", "Tran Thi B", 3000));
        danhSach.add(new TaiKhoan("003", "Le Van C", 7000));

        // Hiển thị danh sách ban đầu
        System.out.println("=== Danh sách tài khoản ban đầu ===");
        for (TaiKhoan tk : danhSach) {
            tk.hienThi();
        }

        // Thực hiện giao dịch
        danhSach.get(0).napTien(2000);
        danhSach.get(1).rutTien(1000);
        for (TaiKhoan tk : danhSach) {
            tk.tinhLaiMotThang(); // cộng lãi tháng
        }

        // Hiển thị sau giao dịch
        System.out.println("\n=== Danh sách tài khoản sau giao dịch và cộng lãi ===");
        for (TaiKhoan tk : danhSach) {
            tk.hienThi();
        }

        // Thay đổi lãi suất
        TaiKhoan.thayDoiLaiSuat(0.07);
        TaiKhoan.hienThiLaiSuat();

        // Tìm kiếm theo số tài khoản
        Scanner sc = new Scanner(System.in);
        System.out.print("\nNhập số tài khoản cần tìm: ");
        String soTKTim = sc.nextLine();
        boolean found = false;
        for (TaiKhoan tk : danhSach) {
            if (tk.getSoTaiKhoan().equals(soTKTim)) {
                System.out.println("Tài khoản tìm thấy:");
                tk.hienThi();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy số tài khoản " + soTKTim);
        }

        // Sắp xếp theo số dư giảm dần
        Collections.sort(danhSach, new Comparator<TaiKhoan>() {
            @Override
            public int compare(TaiKhoan tk1, TaiKhoan tk2) {
                return Double.compare(tk2.getSoDu(), tk1.getSoDu());
            }
        });

        System.out.println("\n=== Danh sách tài khoản sau khi sắp xếp theo số dư giảm dần ===");
        for (TaiKhoan tk : danhSach) {
            tk.hienThi();
        }
    }
}
