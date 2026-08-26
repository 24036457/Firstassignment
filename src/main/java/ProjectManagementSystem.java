/*
 * Student Name: [MULEYA MATODZI]
 * Student Number: [24036457]
 * Module: COM1321 - Object Oriented Programming
 * Assignment: 1
 */

import java.util.ArrayList;
import java.util.Scanner;

// MAIN CLASS
public class ProjectManagementSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Products productManager = new Products();

    public static void main(String[] args) {
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String start = scanner.nextLine();
        
        if (!start.equals("1")) {
            System.out.println("Exiting application...");
            return;
        }
        
        while (true) {
            displayMenu();
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1" -> productManager.saveProduct();
                case "2" -> productManager.searchProduct();
                case "3" -> productManager.updateProduct();
                case "4" -> productManager.deleteProduct();
                case "5" -> productManager.generateReport();
                case "6" -> {
                    System.out.println("Exiting application..."); return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
            
            System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
            String next = scanner.nextLine();
            if (!next.equals("1")) {
                System.out.println("Exiting application...");
                break;
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\nPlease select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");
        System.out.print("Please select one of the following menu items: ");
    }
}

// PRODUCT CLASS
class Product {
    private String productCode, productName, category, warranty, supplier;
    private double price;
    private int stockLevel;

    public Product(String productCode, String productName, String category, String warranty, double price, int stockLevel, String supplier) {
        this.productCode = productCode;
        this.productName = productName;
        this.category = category;
        this.warranty = warranty;
        this.price = price;
        this.stockLevel = stockLevel;
        this.supplier = supplier;
    }

    public String getProductCode() { return productCode; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public String getWarranty() { return warranty; }
    public double getPrice() { return price; }
    public int getStockLevel() { return stockLevel; }
    public String getSupplier() { return supplier; }

    public void setProductCode(String productCode) { this.productCode = productCode; }
    public void setProductName(String productName) { this.productName = productName; }
    public void setCategory(String category) { this.category = category; }
    public void setWarranty(String warranty) { this.warranty = warranty; }
    public void setPrice(double price) { this.price = price; }
    public void setStockLevel(int stockLevel) { this.stockLevel = stockLevel; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
}

// PRODUCTS CLASS - Contains all working methods
class Products {
    private final ArrayList<Product> productList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public void saveProduct() {
        System.out.println("\nCAPTURE A NEW PRODUCT");
        System.out.print("Enter the product code: ");
        String code = scanner.nextLine();
        System.out.print("Enter the product name: ");
        String name = scanner.nextLine();
        
        String category = getValidCategory();
        String warranty = getWarrantyOption();
        
        System.out.print("Enter the price for " + name + " >> ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter the stock level for " + name + " >> ");
        int stock = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter the supplier for " + name + " >> ");
        String supplier = scanner.nextLine();
        
        productList.add(new Product(code, name, category, warranty, price, stock, supplier));
        System.out.println("Product details has been saved successfully!!!");
    }

    private String getValidCategory() {
        while (true) {
            System.out.println("\nSelect the product category:");
            System.out.println("Desktop Computer - 1\nLaptop - 2\nTablet - 3\nPrinter - 4\nGaming Console - 5");
            System.out.print("Product Category >> ");
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> {
                        return "Desktop Computer";
                    }
                    case 2 -> {
                        return "Laptop";
                    }
                    case 3 -> {
                        return "Tablet";
                    }
                    case 4 -> {
                        return "Printer";
                    }
                    case 5 -> {
                        return "Gaming Console";
                    }
                    default -> System.out.println("Invalid category. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter number 1-5.");
            }
        }
    }

    private String getWarrantyOption() {
        System.out.print("\nIndicate the product warranty. Enter (1) for 6 months or any other key for 2 years: ");
        return scanner.nextLine().equals("1") ? "6 months" : "2 years";
    }

    public void searchProduct() {
        System.out.print("\nPlease enter the product code to search: ");
        String code = scanner.nextLine();
        for (Product p : productList) {
            if (p.getProductCode().equalsIgnoreCase(code)) {
                System.out.println("\nPRODUCT SEARCH RESULTS");
                System.out.println("PRODUCT CODE: " + p.getProductCode());
                System.out.println("PRODUCT NAME: " + p.getProductName());
                System.out.println("PRODUCT WARRANTY: " + p.getCategory());
                System.out.println("PRODUCT CATEGORY: " + p.getWarranty());
                System.out.println("PRODUCT PRICE: R " + p.getPrice());
                System.out.println("PRODUCT STOCK LEVELS: " + p.getStockLevel());
                System.out.println("PRODUCT SUPPLIER: " + p.getSupplier());
                return;
            }
        }
        System.out.println("The product cannot be located. Invalid Product");
    }

    public void deleteProduct() {
        System.out.print("\nPlease enter the product code to delete: ");
        String code = scanner.nextLine();
        Product product = findProductByCode(code);
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }
        System.out.print("Are you sure you want to delete this product? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            productList.remove(product);
            System.out.println("Product deleted successfully!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    public void updateProduct() {
        System.out.print("\nPlease enter the product code to update: ");
        String code = scanner.nextLine();
        Product product = findProductByCode(code);
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }
        System.out.print("Update the warranty? (y) Yes, (n) No: ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            product.setWarranty(getWarrantyOption());
        }
        System.out.print("Update the product price? (y) Yes, (n) No: ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Enter the new price for " + product.getProductName() + " >> ");
            product.setPrice(Double.parseDouble(scanner.nextLine()));
        }
        System.out.print("Update the stock level? (y) Yes, (n) No: ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.print("Enter the new stock level for " + product.getProductName() + " >> ");
            product.setStockLevel(Integer.parseInt(scanner.nextLine()));
        }
        System.out.println("Product details has been updated successfully!!!");
    }

    public void generateReport() {
        System.out.println("\nPRODUCT REPORT");
        if (productList.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        int count = 1;
        double totalValue = 0;
        for (Product p : productList) {
            System.out.println("PRODUCT " + count);
            System.out.println("PRODUCT CODE > " + p.getProductCode());
            System.out.println("PRODUCT NAME > " + p.getProductName());
            System.out.println("PRODUCT CATEGORY > " + p.getWarranty());
            System.out.println("PRODUCT WARRANTY > " + p.getProductCode());
            System.out.println("PRODUCT PRICE > " + p.getPrice());
            System.out.println("PRODUCT LEVEL > " + p.getStockLevel());
            System.out.println("PRODUCT SUPPLIER > " + p.getSupplier());
            System.out.println();
            totalValue += p.getPrice();
            count++;
        }
        int totalCount = productList.size();
        ReportData report = new ReportData(totalCount, totalValue, totalValue / totalCount);
        System.out.println("TOTAL PRODUCT COUNT: " + report.getTotalCount());
        System.out.println("TOTAL PRODUCT VALUE: R " + report.getTotalValue());
        System.out.println("AVERAGE PRODUCT VALUE: R " + report.getAverageValue());
    }

    private Product findProductByCode(String code) {
        for (Product p : productList) {
            if (p.getProductCode().equalsIgnoreCase(code)) return p;
        }
        return null;
    }
}

// REPORTDATA CLASS
class ReportData {
    private int totalCount;
    private double totalValue, averageValue;

    public ReportData(int totalCount, double totalValue, double averageValue) {
        this.totalCount = totalCount;
        this.totalValue = totalValue;
        this.averageValue = averageValue;
    }

    public int getTotalCount() { return totalCount; }
    public double getTotalValue() { return totalValue; }
    public double getAverageValue() { return averageValue; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }
    public void setTotalValue(double totalValue) { this.totalValue = totalValue; }
    public void setAverageValue(double averageValue) { this.averageValue = averageValue; }
}