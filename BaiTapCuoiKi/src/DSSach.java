import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import java.util.NoSuchElementException;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();
    private static final String FILE = "SACH.TXT";

    private int viTri(String ma) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.get(i).getMaSach().equalsIgnoreCase(ma.trim())) {
                return i;
            }
        }
        return -1;
    }

    public Sach timTheoMa(String ma) throws NoSuchElementException {
        int i = viTri(ma);
        if (i == -1) {
            throw new NoSuchElementException("Không tìm thấy mã sách " + ma);
        }
        return ds.get(i);
    }

    public void them(Sach sach) {
        if (viTri(sach.getMaSach()) != -1) {
            throw new IllegalArgumentException("Trùng mã sách " + sach.getMaSach());
        }
        ds.add(sach);
    }

    public void sua(String ma, Sach sachMoi) throws NoSuchElementException {
        Sach sachCu = timTheoMa(ma);
        int i = viTri(sachMoi.getMaSach());
        if (i != -1 && ds.get(i) != sachCu) {
            throw new IllegalArgumentException("Trùng mã sách " + sachMoi.getMaSach());
        }
        ds.set(ds.indexOf(sachCu), sachMoi);
    }

    public void xoa(String ma) throws NoSuchElementException {
        ds.remove(timTheoMa(ma));
    }

    public void timTheoTen(String ten) {
        if (ten.isBlank()) {
            throw new IllegalArgumentException("Hãy nhập tên cần tìm.");
        }
        String tuKhoa = ten.trim().toLowerCase(Locale.ROOT);
        boolean thay = false;
        for (Sach s : ds) {
            if (s.getTenSach().toLowerCase(Locale.ROOT).contains(tuKhoa)) {
                System.out.println(s);
                thay = true;
            }
        }
        if (!thay) {
            throw new NoSuchElementException("Không có sách chứa tên này.");
        }
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sách trống.");
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    public void thongKe() {
        double sgk = 0, stk = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                sgk += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                stk += s.tinhThanhTien();
            }
        }
        System.out.printf("Sách giáo khoa: %.2f%nSách tham khảo: %.2f%nTổng cộng: %.2f%n",
                sgk, stk, sgk + stk);
    }

    public double trungBinhDonGia() {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new NoSuchElementException("Chưa có sách tham khảo.");
        }
        return tong / dem;
    }

    public void xuatTheoNXB(String nxb) {
        boolean thay = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
                System.out.println(s);
                thay = true;
            }
        }
        if (!thay) {
            System.out.println("Không có sách giáo khoa của nhà xuất bản này.");
        }
    }

    public void ghiFile() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, StandardCharsets.UTF_8))) {
            for (Sach s : ds) {
                bw.write(s.dongFile());
                bw.newLine();
            }
        }
        System.out.println("Đã ghi " + ds.size() + " sách vào " + FILE);
    }

    private Sach docDong(String dong) {
        String[] a = dong.split("\\|", -1);
        if (a.length != 8) {
            throw new IllegalArgumentException("Cần đủ 8 trường.");
        }
        for (int i = 0; i < a.length; i++) {
            a[i] = a[i].trim();
        }
        int nam = Integer.parseInt(a[4]);
        int sl = Integer.parseInt(a[5]);
        double gia = Double.parseDouble(a[6]);
        if (a[0].equalsIgnoreCase("SGK")) {
            return new SachGiaoKhoa(a[1], a[2], a[3], nam, sl, gia, a[7]);
        }
        if (a[0].equalsIgnoreCase("STK")) {
            return new SachThamKhao(a[1], a[2], a[3], nam, sl, gia, Double.parseDouble(a[7]));
        }
        throw new IllegalArgumentException("Loại sách phải là SGK hoặc STK.");
    }

    public void docFile() throws IOException {
        DSSach tam = new DSSach();
        int soDong = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE, StandardCharsets.UTF_8))) {
            String dong;
            while ((dong = br.readLine()) != null) {
                soDong++;
                try {
                    tam.them(docDong(dong));
                } catch (NumberFormatException e) {
                    System.out.println("Bỏ qua dòng " + soDong + ": sai định dạng số.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Bỏ qua dòng " + soDong + ": " + e.getMessage());
                }
            }
        }
        if (soDong > 0 && tam.ds.isEmpty()) {
            throw new IOException("Không có dòng hợp lệ. Giữ nguyên danh sách.");
        }
        ds = tam.ds;
        System.out.println("Đã đọc " + ds.size() + " sách.");
    }
}
