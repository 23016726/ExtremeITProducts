/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author Tshifhiwa Sincere
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Products products = new Products();

        int choice;

        do {

            products.DisplayMenu();
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    products.CaptureProduct();
                    break;

                case 2:
                    products.SearchProduct();
                    break;

                case 3:
                    products.UpdateProduct();
                    break;

                case 4:
                    products.DeleteProduct();
                    break;

                case 5:
                    products.PrintReport();
                    break;

                case 6:
                    products.ExitApplication();
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");

            }

        } while (choice != 6);

    }
   }

