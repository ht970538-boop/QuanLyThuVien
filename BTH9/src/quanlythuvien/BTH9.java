package quanlythuvien;

import java.util.ArrayList;
import java.util.Scanner;

public class BTH9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<SachGiaoKhoa> dsSachGiaoKhoa = new ArrayList<>();
        ArrayList<SachThamKhao> dsSachThamKhao = new ArrayList<>();

        int n, m;

        // Nhap danh sach sach giao khoa
        System.out.print("Nhap so luong sach giao khoa: ");
        n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap sach giao khoa thu " + (i + 1));

            System.out.print("Ma sach: ");
            String maSach = sc.nextLine();

            System.out.print("Ngay nhap (dd/mm/yyyy): ");
            String ngayNhap = sc.nextLine();

            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());

            System.out.print("So luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());

            System.out.print("Nha xuat ban: ");
            String nhaXuatBan = sc.nextLine();

            System.out.print("Tinh trang (moi/cu): ");
            String tinhTrang = sc.nextLine();

            SachGiaoKhoa sach = new SachGiaoKhoa(
                    maSach, ngayNhap, donGia,
                    soLuong, nhaXuatBan, tinhTrang
            );

            dsSachGiaoKhoa.add(sach);
        }

        // Nhap danh sach sach tham khao
        System.out.print("\nNhap so luong sach tham khao: ");
        m = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < m; i++) {
            System.out.println("\nNhap sach tham khao thu " + (i + 1));

            System.out.print("Ma sach: ");
            String maSach = sc.nextLine();

            System.out.print("Ngay nhap (dd/mm/yyyy): ");
            String ngayNhap = sc.nextLine();

            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(sc.nextLine());

            System.out.print("So luong: ");
            int soLuong = Integer.parseInt(sc.nextLine());

            System.out.print("Nha xuat ban: ");
            String nhaXuatBan = sc.nextLine();

            System.out.print("Thue: ");
            double thue = Double.parseDouble(sc.nextLine());

            SachThamKhao sach = new SachThamKhao(
                    maSach, ngayNhap, donGia,
                    soLuong, nhaXuatBan, thue
            );

            dsSachThamKhao.add(sach);
        }

        // Xuat danh sach sach giao khoa
        System.out.println("\n===== DANH SACH SACH GIAO KHOA =====");

        double tongTienSachGiaoKhoa = 0;

        for (SachGiaoKhoa sach : dsSachGiaoKhoa) {
            sach.hienThiThongTin();
            System.out.println("-------------------------");

            tongTienSachGiaoKhoa += sach.tinhThanhTien();
        }

        // Xuat danh sach sach tham khao
        System.out.println("\n===== DANH SACH SACH THAM KHAO =====");

        double tongTienSachThamKhao = 0;
        double tongDonGia = 0;

        for (SachThamKhao sach : dsSachThamKhao) {
            sach.hienThiThongTin();
            System.out.println("-------------------------");

            tongTienSachThamKhao += sach.tinhThanhTien();
            tongDonGia += sach.getDonGia();
        }

        // Tinh tong thanh tien tung loai sach
        System.out.println("\n===== TONG THANH TIEN =====");
        System.out.println("Tong tien sach giao khoa: " + tongTienSachGiaoKhoa);
        System.out.println("Tong tien sach tham khao: " + tongTienSachThamKhao);
        double tongTienThuVien = tongTienSachGiaoKhoa + tongTienSachThamKhao;
        System.out.println("Tong tien tat ca sach trong thu vien: " + tongTienThuVien);

        // Tinh trung binh cong don gia sach tham khao
        if (dsSachThamKhao.size() > 0) {
            double trungBinhDonGia = tongDonGia / dsSachThamKhao.size();

            System.out.println("Trung binh cong don gia sach tham khao: "
                    + trungBinhDonGia);
        } else {
            System.out.println("Khong co sach tham khao.");
        }

        // Xuat sach giao khoa cua nha xuat ban X
        System.out.println("\n===== SACH GIAO KHOA CUA NHA XUAT BAN X =====");

        for (SachGiaoKhoa sach : dsSachGiaoKhoa) {
            if (sach.getNhaXuatBan().equalsIgnoreCase("X")) {
                sach.hienThiThongTin();
                System.out.println("-------------------------");
            }
        }

        sc.close();
    }
}