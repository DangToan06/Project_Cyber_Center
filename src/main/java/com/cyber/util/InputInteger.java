package com.cyber.util;

import java.util.Scanner;

public class InputInteger {

    public static int readInt(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.err.print("Vui lòng nhập số : ");
            }
        }
    }

    public static double readDouble(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException ex) {
                System.err.print("Vui lòng nhập số thực hợp lệ: ");
            }
        }
    }
}
