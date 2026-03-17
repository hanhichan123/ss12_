package ss12_1;

import ss12_1.business.ProductBusiness;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("*********************QUẢN LÝ SẢN PHẨM********************");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Danh sách sản phẩm");
            System.out.println("3. Cập nhật sản phẩm theo mã sản phẩm");
            System.out.println("4. Xóa sản phẩm theo mã sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Sắp xếp sản phẩm theo số lượng giảm dần");
            System.out.println("8. Thoat");
            System.out.println("Lựa chọn của bạn :  ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    ProductBusiness.addProduct(sc);
                    break;
                case 2:
                    ProductBusiness.displayProduct();
                    break;
                case 3:
                    ProductBusiness.updateProduct(sc);
                    break;
                case 4:
                    ProductBusiness.deleteProduct(sc);
                    break;
                case 5:
                    ProductBusiness.searchProductByName(sc);
                    break;
                case 6:
                    ProductBusiness.sortProductByPriceASC();
                    break;
                case 7:
                    ProductBusiness.sortProductByPriceDES();
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1 đến 8 !");

            }
        } while (true);
    }
}
