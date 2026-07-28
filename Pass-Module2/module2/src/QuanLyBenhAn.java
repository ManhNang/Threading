import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLyBenhAn {
    private static final String FILE_PATH = "data/medical_records.csv";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static List<BenhAn> benhAns = new ArrayList<>();

    public static void mainInit() {
        readFromCSV();
    }

    public static void readFromCSV() {
        benhAns.clear();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                String[] parts = line.split(",", -1);
                if (parts.length < 11)
                    continue;

                int stt = Integer.parseInt(parts[0]);
                String maBA = parts[1];
                String maBN = parts[2];
                String tenBN = parts[3];
                LocalDate ngayNhap = LocalDate.parse(parts[4], DATE_FORMATTER);
                LocalDate ngayRa = LocalDate.parse(parts[5], DATE_FORMATTER);
                String lyDo = parts[6];
                String loaiBA = parts[7];

                if ("THUONG".equalsIgnoreCase(loaiBA)) {
                    double phi = Double.parseDouble(parts[8]);
                    benhAns.add(new BenhAnThuong(stt, maBA, maBN, tenBN, ngayNhap, ngayRa, lyDo, phi));
                } else if ("VIP".equalsIgnoreCase(loaiBA)) {
                    String loaiVIP = parts[9];
                    LocalDate thoiHanVIP = LocalDate.parse(parts[10], DATE_FORMATTER);
                    benhAns.add(new BenhAnVIP(stt, maBA, maBN, tenBN, ngayNhap, ngayRa, lyDo, loaiVIP, thoiHanVIP));
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi đọc file CSV: " + e.getMessage());
        }
    }

    public static void writeToCSV(List<BenhAn> list) {
        File dir = new File("data");
        if (!dir.exists())
            dir.mkdirs();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            bw.write(
                    "STT,MaBenhAn,MaBenhNhan,TenBenhNhan,NgayNhapVien,NgayRaVien,LyDo,LoaiBenhAn,PhiNamVien,LoaiVIP,ThoiHanVIP");
            bw.newLine();

            for (BenhAn ba : list) {
                bw.write(ba.toCSVString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi ghi file CSV: " + e.getMessage());
        }
    }

    public static void themMoiBenhAn(Scanner scanner) {
        int newSTT = 1;
        if (!benhAns.isEmpty()) {
            newSTT = benhAns.get(benhAns.size() - 1).getSoThuTu() + 1;
        }

        String maBenhAn;
        while (true) {
            System.out.print("Nhập Mã bệnh án (định dạng BA-XXX): ");
            maBenhAn = scanner.nextLine().trim();

            if (!maBenhAn.matches("^BA-\\d{3}$")) {
                System.out.println("Lỗi: Mã bệnh án phải đúng định dạng BA-XXX (với XXX là các chữ số)!");
                continue;
            }

            try {
                for (BenhAn benhAn : benhAns) {
                    if (benhAn.getMaBenhAn().equalsIgnoreCase(maBenhAn)) {
                        throw new DuplicateMedicalRecordException("Bệnh án đã tồn tại.");
                    }
                }
                break;
            } catch (DuplicateMedicalRecordException e) {
                System.out.println(e.getMessage() + " Vui lòng nhập lại!");
            }
        }

        System.out.print("Nhập Mã bệnh nhân: ");
        String maBenhNhan = scanner.nextLine().trim();

        System.out.print("Nhập Tên bệnh nhân: ");
        String tenBenhNhan = scanner.nextLine().trim();

        LocalDate ngayNhapVien = nhapNgay(scanner, "Nhập Ngày nhập viện (dd/MM/yyyy): ");

        LocalDate ngayRaVien;
        while (true) {
            ngayRaVien = nhapNgay(scanner, "Nhập Ngày ra viện (dd/MM/yyyy): ");
            if (!ngayRaVien.isBefore(ngayNhapVien)) {
                break;
            }
            System.out.println("Lỗi: Ngày ra viện phải lớn hơn hoặc bằng Ngày nhập viện!");
        }

        System.out.print("Nhập Lý do nhập viện: ");
        String lyDoNhapVien = scanner.nextLine().trim();

        System.out.println("Chọn loại bệnh án: 1. Thường | 2. VIP");
        String loai = scanner.nextLine().trim();

        if ("1".equals(loai)) {
            double phiNamVien = 0;
            while (true) {
                try {
                    System.out.print("Nhập Phí nằm viện (VNĐ): ");
                    phiNamVien = Double.parseDouble(scanner.nextLine().trim());
                    if (phiNamVien >= 0)
                        break;
                    System.out.println("Lỗi: Phí nằm viện phải lớn hơn hoặc bằng 0!");
                } catch (NumberFormatException e) {
                    System.out.println("Lỗi: Vui lòng nhập số!");
                }
            }
            BenhAnThuong bat = new BenhAnThuong(newSTT, maBenhAn, maBenhNhan, tenBenhNhan, ngayNhapVien, ngayRaVien,
                    lyDoNhapVien, phiNamVien);
            benhAns.add(bat);
        } else {
            String loaiVIP;
            while (true) {
                System.out.print("Nhập Gói VIP (VIP I, VIP II, VIP III): ");
                loaiVIP = scanner.nextLine().trim().toUpperCase();
                if ("VIP I".equals(loaiVIP) || "VIP II".equals(loaiVIP) || "VIP III".equals(loaiVIP)) {
                    break;
                }
                System.out.println("Lỗi: Gói VIP chỉ được chọn 1 trong 3 gói: VIP I, VIP II, VIP III!");
            }

            LocalDate thoiHanVIP = nhapNgay(scanner, "Nhập Thời hạn VIP (dd/MM/yyyy): ");

            BenhAnVIP bav = new BenhAnVIP(newSTT, maBenhAn, maBenhNhan, tenBenhNhan, ngayNhapVien, ngayRaVien,
                    lyDoNhapVien, loaiVIP, thoiHanVIP);
            benhAns.add(bav);
        }

        QuanLyBenhAn.writeToCSV(benhAns);
        System.out.println("Thêm mới bệnh án thành công!");
    }

    public static void xoaBenhAn(Scanner scanner) {
        if (benhAns.isEmpty()) {
            System.out.println("Danh sách bệnh án đang trống!");
            return;
        }

        System.out.print("Nhập Mã Bệnh án cần xóa: ");
        String maXoa = scanner.nextLine().trim();

        BenhAn target = null;
        for (BenhAn benhAn : benhAns) {
            if (benhAn.getMaBenhAn().equalsIgnoreCase(maXoa)) {
                target = benhAn;
                break;
            }
        }

        if (target == null) {
            System.out.println("Không tìm thấy bệnh án với mã " + maXoa + "!");
            return;
        }

        System.out.print("Bạn có chắc chắn muốn xóa bệnh án này không? (Yes/No): ");
        String confirm = scanner.nextLine().trim();

        if ("Yes".equalsIgnoreCase(confirm)) {
            benhAns.remove(target);
            QuanLyBenhAn.writeToCSV(benhAns);
            System.out.println("Xóa thành công bệnh án!");
            System.out.println("\n--- DANH SÁCH BỆNH ÁN SAU KHI XÓA ---");
            xemDanhSach();
        } else {
            System.out.println("Đã hủy thao tác xóa. Quay về Menu chính.");
        }
    }

    public static void xemDanhSach() {
        if (benhAns.isEmpty()) {
            System.out.println("Hiện chưa có bệnh án nào trong hệ thống.");
            return;
        }
        System.out.println("\n--- DANH SÁCH BỆNH ÁN ---");
        for (BenhAn benhAn : benhAns) {
            benhAn.hienThiThongTin();
        }
    }

    public static LocalDate nhapNgay(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Lỗi: Ngày phải đúng định dạng dd/MM/yyyy!");
            }
        }
    }
}
