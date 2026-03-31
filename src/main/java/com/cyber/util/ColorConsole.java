package com.cyber.util;

public class ColorConsole {
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String PURPLE = "\u001B[35m";
    public static final String BOLD = "\u001B[1m";
    public static final String WHITE_BOLD = "\033[1;37m";

    public static void clearScreen() {
//        Chuỗi ANSI Escape Codes terminal hiểu là lệnh điều khiển để xóa màn hình
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void printHeader(String title) {
        System.out.println(CYAN + "==========================================================" + RESET);
        System.out.println(WHITE_BOLD + "   " + title.toUpperCase() + RESET);
        System.out.println(CYAN + "==========================================================" + RESET);
    }
}