package quanlythuvien;

public class Sach {

    // Khai bao cac thuoc tinh
    public String maSach;
    public String tieuDe;
    public String tacGia;
    public int namXuatBan;
    public int soLuong;

    // Phuong thuc hien thi thong tin sach
    public void hienThiThongTin() {

        System.out.println("Ma sach: " + maSach);
        System.out.println("Tieu de: " + tieuDe);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.println("So luong: " + soLuong);

        System.out.println("--------------------------------");
    }
}