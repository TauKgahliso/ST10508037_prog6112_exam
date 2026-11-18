/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10508037_prog6112_exam;

//the logic class






public class Product implements IProduct {
    
// example arrays stored inside the class
    public final String[] products = {"Cozy Nights Monarch mattress", "Restonic Barbados mattress", "Sealy Phuket mattress"};
    public final int[][] productsales = {
        {25, 18,20}, // Csales
        {15,10,12}, // Rsales
        {18,15,20}  // Ssales
    };
    
    
    
    // Adds up every single sale in the 2D array
//obtain the total products sold w int GetTotalProductsSold();
    @Override
    public int GetTotalProductsSold()(int[][] productsales) {
        int total = 0; // Start our running total at 0
        // Go through each row (Year 1, then Year 2)
        for (int[] productsales : productsales) {
            // Inside that year, go through each column (Quarter 1, Quarter 2, Quarter 3)
            for (int col = 0; col < productsales.length; col++) {
                // Add the current quarter's sale to our running total
                total += productsales[col];
            }
        }
        return total; // Send back the final sum
    }
    
    
    
//calculate the average products sold w double GetAverageProductSold();
     // Finds the average sale across all quarters
    @Override
    public double GetAverageProductSold() {
        // Call our TotalSales method above so we don't have to write the adding loop again
        int total = 0; // stores the sum of all sales
    int count = 0; // counts how many numbers are in the table

    // loop through each row and column of the class's array (e.g., productSales)
    for (int row = 0; row < productsales.length; row++) {
        for (int col = 0; col < productsales[row].length; col++) {
            total += productsales[row][col]; // add the sale to total
            count++;                         // add 1 to our item counter
        }
    }

    if (count == 0) {
        return 0;
    }

    // divide total by count as a decimal
    return (int) ((double) total / count);
}
    
    

    // Finds the biggest sale in the table
    //determine the most popular product w String GetMostPopularProduct();
    
    @Override
    String GetMostPopularProduct(String[] products, int[] total) {
        int topIndex = 0;
        for (int i = 1; i < total.length; i++) {
            if (total[i] > total[topIndex]) {
                topIndex = i;
            }
        }
        return products[topIndex];
    }
    
    }
