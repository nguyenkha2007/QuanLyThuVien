import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<SachGiaoKhoa> ds1 = new ArrayList<>();
        ArrayList<SachThamKhao> ds2 = new ArrayList<>();

        System.out.print("Nhap so sach giao khoa: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            SachGiaoKhoa s = new SachGiaoKhoa();
            s.nhap(sc);
            ds1.add(s);
        }

        System.out.print("Nhap so sach tham khao: ");
        int m = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < m; i++) {
            SachThamKhao s = new SachThamKhao();
            s.nhap(sc);
            ds2.add(s);
        }

        double tong1 = 0;
        double tong2 = 0;
        double tongGia = 0;

        System.out.println("\nDANH SACH SACH GIAO KHOA");

        for (SachGiaoKhoa s : ds1) {
            s.xuat();
            tong1 += s.tinhThanhTien();
            System.out.println();
        }

        System.out.println("\nDANH SACH SACH THAM KHAO");

        for (SachThamKhao s : ds2) {
            s.xuat();
            tong2 += s.tinhThanhTien();
            tongGia += s.donGia;
            System.out.println();
        }

        System.out.println("Tong tien sach giao khoa: " + tong1);
        System.out.println("Tong tien sach tham khao: " + tong2);

        if (ds2.size() > 0) {
            System.out.println("Don gia trung binh sach tham khao: " + tongGia / ds2.size());
        }

        System.out.println("\nSACH GIAO KHOA CUA NHA XUAT BAN X");

        for (SachGiaoKhoa s : ds1) {
            if (s.nhaXuatBan.equalsIgnoreCase("X")) {
                s.xuat();
            }
        }

        System.out.println("Tong tien tat ca sach: " + (tong1 + tong2));

        sc.close();
    }
}