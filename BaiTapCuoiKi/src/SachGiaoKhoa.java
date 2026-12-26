public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
        tinhTrang = "moi";
    }

    public SachGiaoKhoa(String ma, String ten, String nxb, int nam,
                        int soLuong, double donGia, String tinhTrang) {
        super(ma, ten, nxb, nam, soLuong, donGia);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public final void setTinhTrang(String tinhTrang) {
        if (!"moi".equalsIgnoreCase(tinhTrang) && !"cu".equalsIgnoreCase(tinhTrang)) {
            throw new IllegalArgumentException("Tình trạng chỉ nhận moi hoặc cu.");
        }
        this.tinhTrang = tinhTrang.toLowerCase(java.util.Locale.ROOT);
    }

    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        if (tinhTrang.equals("cu")) {
            return tien * 0.5;
        }
        return tien;
    }

    @Override
    public String dongFile() {
        return "SGK|" + super.dongFile() + "|" + tinhTrang;
    }

    @Override
    public String toString() {
        return "SGK | " + super.toString() + " | Tình trạng: " + tinhTrang
                + " | Thành tiền: " + tinhThanhTien();
    }
}
