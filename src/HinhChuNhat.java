public class HinhChuNhat {
    double width, height;

    public HinhChuNhat(){}

    public HinhChuNhat (double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getDienTich() {
        return (this.width + this.height) * 2;
    }

    public double getChuVi () {
        return this.width + this.height;
    }

    public String hienThi() {
        return "Hình chữ nhật: Chiều dài = " + width + ", chiều rộng = " + height;
    }
}
