import java.time.LocalDate;

public class BenhAnThuong extends BenhAn {
    private double phiNamVien;

    public BenhAnThuong(int soThuTu, String maBenhAn, String maBenhNhan, String tenBenhNhan, LocalDate ngayNhapVien,
            LocalDate ngayRaVien, String lyDoNhapVien, double phiNamVien) {
        super(soThuTu, maBenhAn, maBenhNhan, tenBenhNhan, ngayNhapVien, ngayRaVien, lyDoNhapVien);
        this.phiNamVien = phiNamVien;
    }

    public double getPhiNamVien() {
        return phiNamVien;
    }

    public void setPhiNamVien(double phiNamVien) {
        this.phiNamVien = phiNamVien;
    }

    @Override
    public String toCSVString() {
        return String.format("%d,%s,%s,%s,%s,%s,%s,THUONG,%.0f,,",
                soThuTu, maBenhAn, maBenhNhan, tenBenhNhan,
                ngayNhapVien.format(DATE_FORMATTER), ngayRaVien.format(DATE_FORMATTER),
                lyDoNhapVien, phiNamVien);
    }

    @Override
    public void hienThiThongTin() {
        System.out.printf(
                "Số Thứ Tự: %d | Mã Bệnh Án: %s | Mã Bệnh Nhân: %s | Tên Bệnh Nhân: %s | Ngày Nhập viện: %s | Ngày Ra viện: %s | Lý Do Nhập Viện: %s | Phí Nằm Viện: %.0f VNĐ\n",
                soThuTu, maBenhAn, maBenhNhan, tenBenhNhan,
                ngayNhapVien.format(DATE_FORMATTER), ngayRaVien.format(DATE_FORMATTER),
                lyDoNhapVien, phiNamVien);
    }
}
