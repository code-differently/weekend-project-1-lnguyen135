package org.codedifferently;


import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
/*User Input (Scanner)
Their name
Their budget (double)
A coupon code (String)
 */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter your budget amount :");
        double budget = scanner.nextDouble();
        scanner.nextLine();

        System.out.println(" Enter a valid coupon code  (e.g, SAVE15, SAVE20, SAVE30)");
        String code = scanner.nextLine().trim().toUpperCase();



/*Randomized Data (Random)
A visit ID (example range: 1000–9999)
Three item prices (10- 100 ranges)
A tax rate (5-15%), fee, or discount trigger*/


                // Random data
                Random random = new Random();
                int visitID = random.nextInt(9000) + 1000;

                double priceItem1 = 10 + random.nextDouble() * 90;
                double priceItem2 = 10 + random.nextDouble() * 90;
                double priceItem3 = 10 + random.nextDouble() * 90;

                double taxRate = 5 + random.nextDouble() * 10;

                // Calculations
                double subtotal = priceItem1 + priceItem2 + priceItem3;
                double discount = GenerateReceipt.discount(code, subtotal);
                double tax = subtotal * (taxRate / 100);
                double total = subtotal + tax - discount;

                if (total < 0) total = 0;

                double needed = 0;
                if (budget < total) {
                    needed = total - budget;
                }

                // Print receipt
                GenerateReceipt.printReceipt(
                        visitID,
                        name,
                        priceItem1,
                        priceItem2,
                        priceItem3,
                        subtotal,
                        taxRate,
                        tax,
                        discount,
                        total,
                        code,
                        budget,
                        needed
                );

                scanner.close();
            }
        }
