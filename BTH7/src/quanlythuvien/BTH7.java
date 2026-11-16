package quanlythuvien;

import java.util.ArrayList;

public class BTH7 {

    public static void main(String[] args) {

        // Tao danh sach sach
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        // Tao sach Giai tich
        Sach Toan = new Sach();
        Toan.maSach = "001";
        Toan.tieuDe = "Giai tich";
        Toan.tacGia = "Nguyen Van A";
        Toan.namXuatBan = 2022;
        Toan.soLuong = 5;

        // Tao sach Vat ly
        Sach Ly = new Sach();
        Ly.maSach = "002";
        Ly.tieuDe = "Vat ly";
        Ly.tacGia = "Nguyen Van B";
        Ly.namXuatBan = 2023;
        Ly.soLuong = 10;

        // Tao sach Hoa hoc
        Sach Hoa = new Sach();
        Hoa.maSach = "003";
        Hoa.tieuDe = "Hoa hoc";
        Hoa.tacGia = "Nguyen Van C";
        Hoa.namXuatBan = 2024;
        Hoa.soLuong = 8;

        // Them sach vao danh sach
        danhSachSach.add(Toan);
        danhSachSach.add(Ly);
        danhSachSach.add(Hoa);

        // Hien thi danh sach sach
        System.out.println("===== DANH SACH THU VIEN =====");

        for (int i = 0; i < danhSachSach.size(); i++) {

            System.out.println("\nSach thu " + (i + 1));

            danhSachSach.get(i).hienThiThongTin();
        }
    }
}