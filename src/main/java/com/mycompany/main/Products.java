/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Tshifhiwa Sincere
 */
import java.util.Scanner;
import java.util.ArrayList;

public class Products {
    Scanner input = new Scanner(System.in);
    ArrayList<ReportData> productList = new ArrayList<>();

    // =========================
    // DISPLAY MENU
    // =========================
    public void DisplayMenu() {

        System.out.println("\n======================================");
        System.out.println("     EXTREME IT PRODUCTS SYSTEM");
        System.out.println("======================================");
        System.out.println("1. Capture Product");
        System.out.println("2. Search Product");
        System.out.println("3. Update Product");
        System.out.println("4. Delete Product");
        System.out.println("5. Print Report");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    // =========================
    // CAPTURE PRODUCT
    // =========================
    public void CaptureProduct() {

        System.out.println("\n--- Capture Product ---");

        System.out.print("Enter Product Code: ");
        String code = input.nextLine();

        System.out.print("Enter Product Name: ");
        String name = input.nextLine();

        String category = "";

        while (true) {

            System.out.println("\nSelect Product Category");
            System.out.println("1. Desktop Computer");
            System.out.println("2. Laptop");
            System.out.println("3. Tablet");
            System.out.println("4. Printer");
            System.out.println("5. Gaming Console");
            System.out.print("Choice: ");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1:
                    category = "Desktop Computer";
                    break;
                case 2:
                    category = "Laptop";
                    break;
                case 3:
                    category = "Tablet";
                    break;
                case 4:
                    category = "Printer";
                    break;
                case 5:
                    category = "Gaming Console";
                    break;
                default:
                    System.out.println("Invalid category. Try again.");
                    continue;
            }

            break;
        }

        System.out.print("Warranty (1 = 6 Months, Any Other Key = 2 Years): ");
        String warrantyChoice = input.nextLine();

        String warranty;

        if (warrantyChoice.equals("1")) {
            warranty = "6 Months";
        } else {
            warranty = "2 Years";
        }

        System.out.print("Enter Product Price: R");
        double price = input.nextDouble();

        System.out.print("Enter Stock Level: ");
        int stock = input.nextInt();
        input.nextLine();
        
        System.out.print("Enter Product Supplier: ");
        String supplier = input.nextLine();
        

        ReportData product = new ReportData(
                code,
                name,
                category,
                warranty,
                price,
                stock,
                supplier);

        productList.add(product);

        System.out.println("\nProduct details have been successfully saved.");
    }

    // =========================
    // SEARCH PRODUCT
    // =========================
    public void SearchProduct() {

        System.out.print("\nEnter Product Code: ");
        String code = input.nextLine();

        boolean found = false;

        for (ReportData product : productList) {

            if (product.getProductCode().equalsIgnoreCase(code)) {

                System.out.println("\nProduct Found");
                System.out.println("------------------------");
                System.out.println("Code: "     +     product.getProductCode());
                System.out.println("Name: "     +     product.getProductName());
                System.out.println("Category: " +     product.getProductCategory());
                System.out.println("Warranty: " +     product.getProductWarranty());
                System.out.println("Price: R"   +     product.getProductPrice());
                System.out.println("Stock: "    +     product.getStockLevel());
                System.out.println("Supplier: " +     product.getSupplier());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
        }
    }

    // =========================
    // DELETE PRODUCT
    // =========================
    public void DeleteProduct() {

        System.out.print("\nEnter Product Code to delete: ");
        String code = input.nextLine();

        for (int i = 0; i < productList.size(); i++) {

            if (productList.get(i).getProductCode().equalsIgnoreCase(code)) {

                System.out.print("Are you sure? (Y/N): ");
                String answer = input.nextLine();

                if (answer.equalsIgnoreCase("Y")) {

                    productList.remove(i);
                    System.out.println("Product deleted successfully.");

                } else {

                    System.out.println("Delete cancelled.");

                }

                return;
            }
        }

        System.out.println("Product not found.");
    }
        // =========================
    // UPDATE PRODUCT
    // =========================
    public void UpdateProduct() {

        System.out.print("\nEnter Product Code to update: ");
        String code = input.nextLine();

        for (ReportData product : productList) {

            if (product.getProductCode().equalsIgnoreCase(code)) {

                System.out.println("\nWhat would you like to update?");
                System.out.println("1. Warranty");
                System.out.println("2. Price");
                System.out.println("3. Stock Level");
                System.out.print("Choice: ");

                int choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Warranty (1 = 6 Months, Any Other Key = 2 Years): ");
                        String option = input.nextLine();

                        if (option.equals("1")) {
                            product.setProductWarranty("6 Months");
                        } else {
                            product.setProductWarranty("2 Years");
                        }

                        break;

                    case 2:

                        System.out.print("Enter New Price: R");
                        product.setProductPrice(input.nextDouble());
                        input.nextLine();

                        break;

                    case 3:

                        System.out.print("Enter New Stock Level: ");
                        product.setStockLevel(input.nextInt());
                        input.nextLine();

                        break;

                    default:

                        System.out.println("Invalid choice.");
                        return;
                }

                System.out.println("Product updated successfully.");
                return;
            }
        }

        System.out.println("Product not found.");
    }
        // =========================
    // PRINT REPORT
    // =========================
    public void PrintReport() {

        if (productList.isEmpty()) {

            System.out.println("\nNo products available.");
            return;
        }

        System.out.println("\n========== PRODUCT REPORT ==========");

        for (ReportData product : productList) {

            System.out.println("-----------------------------------");
            System.out.println("Product Code : " + product.getProductCode());
            System.out.println("Product Name : " + product.getProductName());
            System.out.println("Category     : " + product.getProductCategory());
            System.out.println("Warranty     : " + product.getProductWarranty());
            System.out.println("Price        : R"+ product.getProductPrice());
            System.out.println("Stock Level  : " + product.getStockLevel());
            System.out.println("Supplier     :"  + product.getSupplier());
        }

        System.out.println("-----------------------------------");
    }
        // =========================
    // EXIT APPLICATION
    // =========================
    public void ExitApplication() {

        System.out.println("\nThank you for using Extreme IT Products.");
        System.out.println("Application Closed.");

    }

}
