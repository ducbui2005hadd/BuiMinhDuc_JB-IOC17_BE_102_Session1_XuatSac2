import java.util.Scanner;
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Nhap van toc (km/h): ");
    double vanToc = scanner.nextDouble();
    System.out.print("Nhap thoi gian (gio): ");
    double thoiGian = scanner.nextDouble();
    String ketQua = (vanToc < 0 || thoiGian < 0)
                ? "Loi: Van toc hoac thoi gian khong duoc nho hon 0!"
                : "Quang duong = " + (vanToc * thoiGian) + " (km)";
    System.out.println(ketQua);
    scanner.close();
}