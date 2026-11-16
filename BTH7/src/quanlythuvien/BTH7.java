
package quanlythuvien;

import java.util.ArrayList;

public class BTH7 {

    public static void main(String[] args) {

        ArrayList<Sach> danhSachSach = new ArrayList<>();

        // Tao sach Giai tich
        Sach Toan = new Sach("001", "Giai tich",
                "Nguyen Van A", 2022, 5);

        // Tao sach Vat ly
        Sach Ly = new Sach("002", "Vat ly",
                "Nguyen Van B", 2023, 10);

        // Tao sach Hoa hoc
        Sach Hoa = new Sach("003", "Hoa hoc",
                "Nguyen Van C", 2024, 8);

        // Them sach vao danh sach
        danhSachSach.add(Toan);
        danhSachSach.add(Ly);
        danhSachSach.add(Hoa);

        // Hien thi danh sach sach
        System.out.println("===== DANH SACH THU VIEN =====");

        for (int i = 0; i < danhSachSach.size(); i++) {
            System.out.println("\nSach thu " + (i + 1));
            danhSachSach.get(i).inthongtinsach();
        }
    }
}
