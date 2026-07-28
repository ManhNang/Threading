import java.time.LocalDate;

public class BenhAnVIP extends BenhAn {
    private String loaiVIP;
    private LocalDate thoiHanVIP;

    public BenhAnVIP(int soThuTu, String maBenhAn, String maBenhNhan, String tenBenhNhan, LocalDate ngayNhapVien,
            LocalDate ngayRaVien,
            String lyDoNhapVien, String loaiVIP, LocalDate thoiHanVIP) {
        super(soThuTu, maBenhAn, maBenhNhan, tenBenhNhan, ngayNhapVien, ngayRaVien, lyDoNhapVien);
        this.loaiVIP = loaiVIP;
        this.thoiHanVIP = thoiHanVIP;
    }

    public String getLoaiVIP() {
        return loaiVIP;
    }

    public void setLoaiVIP(String loaiVip) {
        this.loaiVIP = loaiVip;
    }

    @Override
    public String toCSVString() {
        return String.format("%d,%s,%s,%s,%s,%s,%s,VIP,,%s,%s",
                soThuTu, maBenhAn, maBenhNhan, tenBenhNhan,
                ngayNhapVien.format(DATE_FORMATTER), ngayRaVien.format(DATE_FORMATTER),
                lyDoNhapVien, loaiVIP, thoiHanVIP.format(DATE_FORMATTER));
    }

    public void hienThiThongTin() {
        System.out.printf(
                "Số Thứ Tự: %d | Mã Bệnh Án: %s | Mã Bệnh Nhân: %s | Tên Bệnh Nhân: %s | Ngày Nhập viện: %s | Ngày Ra viện: %s | Lý Do Nhập Viện: %s | Loại VIP: %s | Thời Hạn VIP: %s\n",
                soThuTu, maBenhAn, maBenhNhan, tenBenhNhan,
                ngayNhapVien.format(DATE_FORMATTER), ngayRaVien.format(DATE_FORMATTER),
                lyDoNhapVien, loaiVIP, thoiHanVIP.format(DATE_FORMATTER));
    }
}