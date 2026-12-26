import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private int soLuong;
    private double donGia;

    public Sach() {
        this("S00", "Chưa đặt tên", "Chưa rõ", Year.now().getValue(), 1, 0);
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan,
                int namXuatBan, int soLuong, double donGia) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setSoLuong(soLuong);
        setDonGia(donGia);
    }

    private String kiemTraChuoi(String giaTri, String tenTruong) {
        if (giaTri == null || giaTri.isBlank() || giaTri.contains("|")
                || giaTri.contains("\n") || giaTri.contains("\r")) {
            throw new IllegalArgumentException(tenTruong + " không được trống, xuống dòng hoặc chứa dấu |.");
        }
        return giaTri.trim();
    }

    public String getMaSach() {
        return maSach;
    }

    public final void setMaSach(String maSach) {
        this.maSach = kiemTraChuoi(maSach, "Mã sách");
    }

    public String getTenSach() {
        return tenSach;
    }

    public final void setTenSach(String tenSach) {
        this.tenSach = kiemTraChuoi(tenSach, "Tên sách");
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public final void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = kiemTraChuoi(nhaXuatBan, "Nhà xuất bản");
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public final void setNamXuatBan(int namXuatBan) {
        int hienTai = Year.now().getValue();
        if (namXuatBan < 1 || namXuatBan > hienTai) {
            throw new IllegalArgumentException("Năm xuất bản phải từ 1 đến " + hienTai + ".");
        }
        this.namXuatBan = namXuatBan;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public final void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0.");
        }
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public final void setDonGia(double donGia) {
        if (!Double.isFinite(donGia) || donGia < 0) {
            throw new IllegalArgumentException("Đơn giá phải là số hữu hạn không âm.");
        }
        this.donGia = donGia;
    }

    @Override
    public abstract double tinhThanhTien();

    public String dongFile() {
        return maSach + "|" + tenSach + "|" + nhaXuatBan + "|" + namXuatBan
                + "|" + soLuong + "|" + donGia;
    }

    @Override
    public String toString() {
        return maSach + " | " + tenSach + " | NXB " + nhaXuatBan + " (" + namXuatBan
                + ") | SL: " + soLuong + " | Đơn giá: " + donGia;
    }
}
