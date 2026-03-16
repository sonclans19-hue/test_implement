package maagemeproduct;

import data.Product;
import java.util.HashMap;
import java.util.Scanner;

public class MaagemeProduct {

    static Scanner sc = new Scanner(System.in);

    static HashMap<String, Product> sown = new HashMap<>();

    public static void main(String[] args) {
        int choice;
        do {

            System.out.println("-----Menu------");
            System.out.println("1.Thêm sản phẩm");
            System.out.println("2.In danh sách sản phẩm");
            System.out.println("3.Tìm sản phẩm theo ID");
            System.out.println("4.Xoá sản phẩm");
            System.out.println("5.Tìm sản phẩm theo phẩm giá cao nhất");
            System.out.println("6.exit");
            System.out.print("Your choice:");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    Product x = Lamsanpham();
                    sown.put(x.getId(), x);
                    break;
                case 2:
                    danhsachsanpham();
                    break;
                case 3:
                    finproducbyid();
                    break;
                case 4:
                    removeproduct();
                    break;
                case 5:
                    Product k = findthebest();
                    k.Showin4();
                    break;
                
                default:
                    System.out.println("Lua chon k hop le");
                    break;
            }

        } while (choice != 6);
    }

    public static Product Lamsanpham() {

        System.out.print("Nhập id sản phẩm:");
        String id = sc.nextLine();
        System.out.print("Nhập tên sản phầm");
        String name = sc.nextLine();
        System.out.print("Nhập giá:");
        double price = Double.parseDouble(sc.nextLine());
        Product x = new Product(id, name, price);
        return x;
    }

    public static void danhsachsanpham() {
        for (String k : sown.keySet()) {
            System.out.println("San pham:" + k + "value" + sown.get(k));

        }

    }

    public static void finproducbyid() {
        System.out.println("Nhap id");
        String id = sc.nextLine();
        Product value = sown.get(id);
        if (value != null) {
            value.Showin4();
        } else {
            System.out.println("KO tim thay");
        }
    }

    public static void removeproduct() {
        System.out.println("Nhap san pham  muon xoa:");
        String id = sc.nextLine();
        Product x = sown.get(id);
        if (x != null) {
            sown.remove(id);
        } else {
            System.out.println("Khong co");
        }

    }

    public static Product findthebest() {
        Product max = null;
        for (Product p : sown.values()) {
            if (max == null || max.getPrice() <= p.getPrice()) {
                max = p;
            }
        }
        return max;
    }

}
