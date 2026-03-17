package ss12_1.entity;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Product {
    private int productID;
    private String productName;
    private float  productPrice;
    private String pruductCategory;
    private int productQuantity;
    private static Set<String> productNames = new HashSet<>();
    private static int count = 1;

    public Product() {
        this.productID = count++;
    }

    public Product(int productID, String productName, float productPrice, String pruductCategory, int productQuantity) {
        this.productID = productID;
        this.productName = productName;
        this.productPrice = productPrice;
        this.pruductCategory = pruductCategory;
        this.productQuantity = productQuantity;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public String getPruductCategory() {
        return pruductCategory;
    }

    public void setPruductCategory(String pruductCategory) {
        this.pruductCategory = pruductCategory;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(int productQuantity) {
        this.productQuantity = productQuantity;
    }

    public static Set<String> getProductNames() {
        return productNames;
    }

    public static void setProductNames(Set<String> productNames) {
        Product.productNames = productNames;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Product.count = count;
    }

    public void inputData(Scanner sc) {

        while (true) {
            System.out.println("Nhập vào tên sản phẩm : ");
            String productName =  sc.nextLine();
            if(productName.length() <= 10 || productName.length() >= 50) {
                System.err.println("Tên sản phẩm phải từ 10 - 50 ký tự ");
            } else if (productNames.contains(productName)) {
                System.err.println("Tên đã tồn tại !!!");
            } else {
                this.productName = productName;
                productNames.add(productName);
                break;
            }
        }

        while (true) {
            try {
                System.out.println("Nhập vào giá sản phẩm : ");
                float  productPrice = Float.parseFloat(sc.nextLine());
                if(productPrice <= 0) {
                    System.err.println("Giá phải lớn hơn 0 !");
                } else {
                    this.productPrice = productPrice;
                    break;
                }

            } catch (Exception e) {
                System.err.println("Giá phải là số !!!");
            }
        }
        System.out.println("Nhập vào danh mục sản phẩm : ");
        this.pruductCategory = sc.nextLine();
        System.out.println("Nhập vào số lượng sản phẩm : ");
        this.productQuantity = Integer.parseInt(sc.nextLine());

    }

    @Override
    public String toString() {
        return
                "ID : " + productID +
                ", Tên sản phẩm : '" + productName + '\'' +
                ", Giá sản phẩm : " + productPrice +
                ", Tên danh mục : '" + pruductCategory + '\'' +
                ", Số lượng tồn kho : " + productQuantity +
                '}';
    }
}
