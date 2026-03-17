package ss12_1.business;

import ss12_1.entity.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductBusiness {
    private static final List<Product> productList = new ArrayList<Product>();

    // Thêm mới sản phẩm
    public static void addProduct(Scanner sc) {
        Product  product = new Product();
        product.inputData(sc);
        productList.add(product);
    }

    // Hiển thị danh sách sản phẩm

    public static void displayProduct() {
        for(Product product: productList) {
            System.out.println(product.toString());
        }
    }

    // tìm sản phẩm

    public static Product findProductById(int id) {
        for(Product product: productList) {
            if (product.getProductID() == id) {
                return product;
            }
        }
        return  null;
    }

    // Cập nhật sản phẩm theo mã sản phẩm

    public static void updateProduct(Scanner sc) {
        System.out.println("Nhập vào mã sản phẩm cânf sửa : ");
        int id = Integer.parseInt(sc.nextLine());
        Product product = findProductById(id);
        if (product != null) {
            System.out.println("Nhập vào tên mới : ");
            product.setProductName(sc.nextLine());
            System.out.println("Nhập vào giá mới : ");
            product.setProductPrice(Float.parseFloat(sc.nextLine()));
            System.out.println("Nhập vào danh mục mới : ");
            product.setPruductCategory(sc.nextLine());
            System.out.println("Nhập vào số lượng mới : ");
            product.setProductQuantity(Integer.parseInt(sc.nextLine()));
            System.out.println("Cập nhật sản phẩm thành công !!! ");
        } else {
            System.out.println("Không tìm được sản phẩm có ID : " + id);
        }

    }

        // Xóa sản phẩm :
    public static void deleteProduct(Scanner sc) {
        System.out.println("Nhập vào mã sản phẩm cần xóa : ");
        int id = Integer.parseInt(sc.nextLine());
        Product product = findProductById(id);
        if (product != null) {
            productList.remove(product);
        } else {
            System.out.println("Không tìm được sản phẩm có ID : " +id);
        }
    }

        // Tìm sản phẩm theo tên
    public static void searchProductByName(Scanner sc) {
        System.out.println("Nhập vào tên cần tìm : ");
        String name = sc.nextLine();
        for(Product product: productList) {
            if (product.getProductName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(product.toString());
            }
        }
    }

    // sắp xếp theo giá tăng dần
    public static void sortProductByPriceASC() {
        productList.sort((o1,o2)->(int) (o1.getProductPrice()-o2.getProductPrice()));
        System.out.println("Danh sách sản phẩm theo giá tănng dần : ");
        displayProduct();
    }

    // sắp xếp theo số lượng giảm dần :
    public static void sortProductByPriceDES() {
        productList.sort((o1,o2)->(int) (o2.getProductQuantity()-o1.getProductQuantity()));
        System.out.println("Danh sách sản phẩm theo số lượng giảm dần : ");
        displayProduct();
    }
}
