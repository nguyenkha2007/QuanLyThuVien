import java.util.Scanner;

public abstract class Sach implements IThanhtien {
    public String maSach;
    public String nhaXuatBan;
    public int ngay, thang, nam;
    public double donGia;
    public int soLuong;

    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();

        System.out.print("Nhap nha xuat ban: ");
        nhaXuatBan = sc.nextLine();

        System.out.print("Nhap ngay: ");
        ngay = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap thang: ");
        thang = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap nam: ");
        nam = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }

    public void xuat() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
        System.out.println("Ngay xuat ban: " + ngay + "/" + thang + "/" + nam);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
    }
}