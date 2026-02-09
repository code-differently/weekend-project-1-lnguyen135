package org.codedifferently;

import org.w3c.dom.ls.LSOutput;

import java.util.Locale;
import java.util.Scanner;

public class GenerateReceipt {
/*
Use variables and methods correctly
Collect user input using Scanner
Generate random values using the Random class
Perform calculations using the Math class
Manipulate and validate text using the String class
Use conditionals (if / else) to control program flow
Organize logic across multiple classes
 */

        public static double discount(String code, double subtotal) {
            if (code.isEmpty()) return 0;

            if (code.equals("SAVE15")) return subtotal * 0.15; // 15 % discount
            if (code.equals("SAVE20")) return subtotal * 0.20;
            if (code.equals("SAVE30")) return subtotal * 0.30;

            return 0;
        }

        public static void printReceipt(
                int visitId,
                String name,
                double price1,
                double price2,
                double price3,
                double subtotal,
                double taxRate,
                double tax,
                double discount,
                double total,
                String code,
                double budget,
                double needed
        ) {
            System.out.println("\n----- RECEIPT FROM KOHL's STORE-----");
            System.out.println("ID Code : " + visitId);
            System.out.println("Receipt Code : " + name.substring(0,2).toUpperCase(Locale.ROOT)+"-" + visitId);
            System.out.println("Customer: " + name);
            System.out.println("-------------------");
            System.out.println("Item 1: $" + round(price1));
            System.out.println("Item 2: $" + round(price2));
            System.out.println("Item 3: $" + round(price3));
            System.out.println("-------------------");
            System.out.println("Subtotal: $" + round(subtotal));
            System.out.println("Item Tax (" + round(taxRate) + "%): $" + round(tax));

            if (discount > 0) {
                System.out.println("Discount (" + code + "): -$" + round(discount));
            }

            System.out.println("-------------------");
            System.out.println("Final Total: $" + round(total));
            System.out.println("Your Budget: $" + round(budget));

            if (needed > 0) {
                System.out.println("You need $" + round(needed) + " more to complete the order.");
            } else {
                System.out.println("You have enough budget.");
            }

            System.out.println("-------------------");
        }

        private static double round(double value) {
            return Math.round(value * 100.0) / 100.0;
        }
    }
