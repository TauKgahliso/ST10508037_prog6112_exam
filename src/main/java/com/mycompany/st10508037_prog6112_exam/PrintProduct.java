/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10508037_prog6112_exam;

//display class
public class PrintProduct  {

    public static void main(String[] args) {
        
    private final String[] products = {"Cozy Nights Monarch mattress", "Restonic Barbados mattress", "Sealy Phuket mattress"};
    private final int[][] productsales = {
        {25, 18,20}, // Csales
        {15,10,12}, // Rsales
        {18,15,20}  // Ssales
    };
        // 1D arrays to hold the text labels for our rows and columns
        String[] sales = {"enter number of sales for month 1 for Cozy Nights Monarch mattress:","enter number of sales for month 2 for Cozy Nights Monarch mattress:","enter number of sales for month 3 for Cozy Nights Monarch mattress:"+
        "/nenter number of sales for month 1 for Restonic Barbados mattress:","enter number of sales for month 2 for Restonic Barbados mattress:","enter number of sales for month 3 for Restonic Barbados mattress:" +
        "/nenter number of sales for month 1 for Sealy Phuket mattress:","enter number of sales for month 2 for Sealy Phuket mattress:","enter number of sales for month 3 for Sealy Phuket mattress:"};
        


        Product calculator = new Product();   
        
        // Header row
        System.out.println("PRODUCT SALES REPORT - 2026");
        System.out.println();
        System.out.printf("%-15s", "");

        // Data rows; the totals are collected in a single-dimensional array
        int[] totals = new int[products.length];
        for (int r = 0; r < products.length; r++) {
            System.out.printf("%-15s", products[r]);
            for (int c = 0; c < months.length; c++) {
                System.out.printf("%-10d", productsales[r][c]);
            }
            System.out.println();
            totals[r] = productsales.TotalProductSales(sales[r]);
        }
        System.out.println();

       
        for (int r = 0; r < productsales.length; r++) {
            System.out.println("Total movie ticket sales for " + products[r] + " " + totals[r]);
        }
        System.out.println();

        
        System.out.println("most popular product: " 
    }
