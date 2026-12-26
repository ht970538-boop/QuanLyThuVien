import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static String nhap(String loiNhac) {
        System.out.print(loiNhac);
        return sc.nextLine().trim();
    }

    private static Sach nhapSach() {
        String loai = nhap("1. Sách giáo khoa   2. Sách tham khảo. Chọn loại: ");
        if (!loai.equals("1") && !loai.equals("2")) {
            throw new IllegalArgumentException("Chỉ chọn loại 1 hoặc 2.");
        }
        String ma = nhap("Mã sách: ");
        String ten = nhap("Tên sách: ");
        String nxb = nhap("Nhà xuất bản: ");
        int nam = Integer.parseInt(nhap("Năm xuất bản: "));
        int sl = Integer.parseInt(nhap("Số lượng: "));
        double gia = Double.parseDouble(nhap("Đơn giá: "));
        if (loai.equals("1")) {
            String tinhTrang = nhap("Tình trạng (moi/cu): ");
            return new SachGiaoKhoa(ma, ten, nxb, nam, sl, gia, tinhTrang);
        }
        double thue = Double.parseDouble(nhap("Tiền thuế: "));
        return new SachThamKhao(ma, ten, nxb, nam, sl, gia, thue);
    }

    private static void menu() {
        System.out.println("\nQUẢN LÝ THƯ VIỆN");
        System.out.println("1. Thêm sách");
        System.out.println("2. Sửa sách theo mã");
        System.out.println("3. Xóa sách theo mã");
        System.out.println("4. Tìm theo mã");
        System.out.println("5. Tìm theo tên");
        System.out.println("6. Hiển thị danh sách");
        System.out.println("7. Thống kê thành tiền");
        System.out.println("8. Trung bình đơn giá sách tham khảo");
        System.out.println("9. Sách giáo khoa theo nhà xuất bản");
        System.out.println("10. Ghi đè SACH.TXT");
        System.out.println("11. Đọc SACH.TXT thay danh sách hiện tại");
        System.out.println("0. Thoát");
    }

    public static void main(String[] args) {
        DSSach ds = new DSSach();
        ds.them(new SachGiaoKhoa("GK01", "Toán 10", "Giáo dục", 2023, 4, 25000, "moi"));
        ds.them(new SachGiaoKhoa("GK02", "Ngữ văn 11", "Giáo dục", 2024, 2, 30000, "cu"));
        ds.them(new SachThamKhao("TK01", "Lập trình Java", "Trẻ", 2022, 3, 80000, 10000));
        System.out.println("Danh sách mẫu. Chọn 11 để đọc dữ liệu đã lưu.");
        ds.hienThi();

        String chon;
        do {
            menu();
            System.out.print("Chọn: ");
            if (!sc.hasNextLine()) {
                break;
            }
            chon = sc.nextLine().trim();
            try {
                switch (chon) {
                    case "1":
                        ds.them(nhapSach());
                        System.out.println("Đã thêm sách.");
                        break;
                    case "2":
                        String ma = nhap("Mã cần sửa: ");
                        System.out.println(ds.timTheoMa(ma));
                        System.out.println("Nhập lại đầy đủ thông tin, kể cả mã sách:");
                        ds.sua(ma, nhapSach());
                        System.out.println("Đã sửa sách.");
                        break;
                    case "3":
                        ds.xoa(nhap("Mã cần xóa: "));
                        System.out.println("Đã xóa sách.");
                        break;
                    case "4":
                        System.out.println(ds.timTheoMa(nhap("Mã cần tìm: ")));
                        break;
                    case "5":
                        ds.timTheoTen(nhap("Nhập một phần tên sách: "));
                        break;
                    case "6":
                        ds.hienThi();
                        break;
                    case "7":
                        ds.thongKe();
                        break;
                    case "8":
                        System.out.printf("Trung bình đơn giá: %.2f%n", ds.trungBinhDonGia());
                        break;
                    case "9":
                        ds.xuatTheoNXB(nhap("Tên nhà xuất bản: "));
                        break;
                    case "10":
                        if (nhap("Ghi đè file (y/n)? ").equalsIgnoreCase("y")) {
                            ds.ghiFile();
                        }
                        break;
                    case "11":
                        if (nhap("Thay danh sách bằng dữ liệu trong file (y/n)? ").equalsIgnoreCase("y")) {
                            ds.docFile();
                        }
                        break;
                    case "0":
                        System.out.println("Kết thúc chương trình.");
                        break;
                    default:
                        System.out.println("Hãy chọn từ 0 đến 11.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Sai định dạng số. Dùng dấu chấm cho phần thập phân.");
            } catch (IllegalArgumentException | NoSuchElementException e) {
                System.out.println("Lỗi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Lỗi file: " + e.getMessage());
            }
        } while (!chon.equals("0"));
    }
}
