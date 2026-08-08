/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author Tshifhiwa Sincere
 */
public class ReportData {
     private String productCode;
    private String productName;
    private String productCategory;
    private String productWarranty;
    private double productPrice;
    private int stockLevel;
    private String Supplier;
    public ReportData() {

    }

    public ReportData(String productCode, String productName,
            String productCategory, String productWarranty,
            double productPrice, int stockLevel , String Supplier) {

        this.productCode = productCode;
        this.productName = productName;
        this.productCategory = productCategory;
        this.productWarranty = productWarranty;
        this.productPrice = productPrice;
        this.stockLevel = stockLevel;
        this.Supplier = Supplier;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public String getProductWarranty() {
        return productWarranty;
    }

    public void setProductWarranty(String productWarranty) {
        this.productWarranty = productWarranty;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getStockLevel() {
        return stockLevel;
    }

    public void setStockLevel(int stockLevel) {
        this.stockLevel = stockLevel;
    }
    
    public String getSupplier(){
        return Supplier;
    }
   public void setSupplier(String Supplier){
       this.Supplier = Supplier;
   }
}
