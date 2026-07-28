import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuanLyBenhAn.readFromCSV();
        while (true) {
            System.out.println("\n-- CHƯƠNG TRÌNH QUẢN LÝ BỆNH ÁN --");
            System.out.println("1. Thêm mới");
            System.out.println("2. Xóa");
            System.out.println("3. Xem danh sách");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng (1-4): ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    QuanLyBenhAn.themMoiBenhAn(scanner);
                    break;
                case "2":
                    QuanLyBenhAn.xoaBenhAn(scanner);
                    break;
                case "3":
                    QuanLyBenhAn.xemDanhSach();
                    break;
                case "4":
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        }
    }
}
