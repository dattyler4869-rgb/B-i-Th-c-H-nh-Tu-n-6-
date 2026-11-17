
import java.util.ArrayList;
import java.util.Scanner;

// Lop Sach cha
class Sach {
    protected String maSach;
    protected int ngay, thang, nam;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public void nhap(Scanner sc) {
        System.out.print("Ma sach: ");
        maSach = sc.nextLine();

        System.out.print("Ngay nhap: ");
        ngay = Integer.parseInt(sc.nextLine());

        System.out.print("Thang nhap: ");
        thang = Integer.parseInt(sc.nextLine());

        System.out.print("Nam nhap: ");
        nam = Integer.parseInt(sc.nextLine());

        System.out.print("Don gia: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("So luong: ");
        soLuong = Integer.parseInt(sc.nextLine());

        System.out.print("Nha xuat ban: ");
        nhaXuatBan = sc.nextLine();
    }

    public double thanhTien() {
        return 0;
    }

    public void xuat() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ngay nhap: " + ngay + "/" + thang + "/" + nam);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Nha xuat ban: " + nhaXuatBan);
        System.out.println("Thanh tien: " + thanhTien());
    }
}

// Sach giao khoa
class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);

        System.out.print("Tinh trang (moi/cu): ");
        tinhTrang = sc.nextLine();
    }

    @Override
    public double thanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Tinh trang: " + tinhTrang);
    }
}

// Sach tham khao
class SachThamKhao extends Sach {
    private double thue;

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);

        System.out.print("Thue: ");
        thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double thanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Thue: " + thue);
    }
}

// Chuong trinh chinh
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<SachGiaoKhoa> dsGiaoKhoa = new ArrayList<>();
        ArrayList<SachThamKhao> dsThamKhao = new ArrayList<>();

        int chon;

        do {
            System.out.println("\n========== QUAN LY SACH THU VIEN ==========");
            System.out.println("1. Nhap sach giao khoa");
            System.out.println("2. Nhap sach tham khao");
            System.out.println("3. Xuat danh sach sach");
            System.out.println("4. Tong thanh tien tung loai sach");
            System.out.println("5. Trung binh cong don gia sach tham khao");
            System.out.println("6. Xuat sach giao khoa cua nha xuat ban X");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    SachGiaoKhoa sgk = new SachGiaoKhoa();
                    sgk.nhap(sc);
                    dsGiaoKhoa.add(sgk);
                    break;

                case 2:
                    SachThamKhao stk = new SachThamKhao();
                    stk.nhap(sc);
                    dsThamKhao.add(stk);
                    break;

                case 3:
                    System.out.println("\n--- DANH SACH SACH GIAO KHOA ---");
                    for (SachGiaoKhoa s : dsGiaoKhoa) {
                        s.xuat();
                        System.out.println("----------------");
                    }

                    System.out.println("\n--- DANH SACH SACH THAM KHAO ---");
                    for (SachThamKhao s : dsThamKhao) {
                        s.xuat();
                        System.out.println("----------------");
                    }
                    break;

                case 4:
                    double tongSGK = 0;
                    double tongSTK = 0;

                    for (SachGiaoKhoa s : dsGiaoKhoa) {
                        tongSGK += s.thanhTien();
                    }

                    for (SachThamKhao s : dsThamKhao) {
                        tongSTK += s.thanhTien();
                    }

                    System.out.println("Tong tien sach giao khoa: " + tongSGK);
                    System.out.println("Tong tien sach tham khao: " + tongSTK);
                    break;

                case 5:
                    double tongGia = 0;

                    for (SachThamKhao s : dsThamKhao) {
                        tongGia += s.donGia;
                    }

                    if (dsThamKhao.size() > 0) {
                        System.out.println("Trung binh cong don gia: "
                                + tongGia / dsThamKhao.size());
                    } else {
                        System.out.println("Chua co sach tham khao!");
                    }
                    break;

                case 6:
                    System.out.println("\nSach giao khoa cua nha xuat ban X:");

                    for (SachGiaoKhoa s : dsGiaoKhoa) {
                        if (s.nhaXuatBan.equalsIgnoreCase("X")) {
                            s.xuat();
                            System.out.println("----------------");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (chon != 0);

        sc.close();
    }
}
