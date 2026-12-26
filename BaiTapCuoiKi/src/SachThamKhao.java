public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
        thue = 0;
    }

    public SachThamKhao(String ma, String ten, String nxb, int nam,
                        int soLuong, double donGia, double thue) {
        super(ma, ten, nxb, nam, soLuong, donGia);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public final void setThue(double thue) {
        if (!Double.isFinite(thue) || thue < 0) {
            throw new IllegalArgumentException("Thuế phải là số hữu hạn không âm.");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String dongFile() {
        return "STK|" + super.dongFile() + "|" + thue;
    }

    @Override
    public String toString() {
        return "STK | " + super.toString() + " | Thuế: " + thue
                + " | Thành tiền: " + tinhThanhTien();
    }
}
