class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    // Constructor
    public HinhChuNhat(double chieuDai, double chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    // Phương thức tính chu vi
    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    // Phương thức tính diện tích
    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    // Hiển thị thông tin hình chữ nhật
    public void hienThiThongTin() {
        System.out.println("Chiều dài: " + chieuDai);
        System.out.println("Chiều rộng: " + chieuRong);
        System.out.println("Chu vi: " + tinhChuVi());
        System.out.println("Diện tích: " + tinhDienTich());
        System.out.println("-----------------------");
    }
}

public class bài1 {
    public static void main(String[] args) {
        // Tạo một số đối tượng hình chữ nhật
        HinhChuNhat hcn1 = new HinhChuNhat(5, 3);
        HinhChuNhat hcn2 = new HinhChuNhat(10, 4);
        HinhChuNhat hcn3 = new HinhChuNhat(7.5, 2.5);

        // Hiển thị thông tin các hình chữ nhật
        hcn1.hienThiThongTin();
        hcn2.hienThiThongTin();
        hcn3.hienThiThongTin();
    }
}