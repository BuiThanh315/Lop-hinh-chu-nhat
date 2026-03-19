void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Nhập chiều dài: ");
    double width = scanner.nextDouble();
    System.out.print("Nhập chiều rộng: ");
    double height = scanner.nextDouble();

    HinhChuNhat hinhChuNhat = new HinhChuNhat(width, height);
    System.out.println(hinhChuNhat.hienThi());
    System.out.println("Chu vi: " + hinhChuNhat.getChuVi());
    System.out.println("Diện tích: " + hinhChuNhat.getDienTich());
}
