package com.cyber.view;

import com.cyber.util.ColorConsole;

import java.util.Scanner;

public class AuthView {
    private Scanner scanner = new Scanner(System.in);

    public int showMainMenu() {
        ColorConsole.clearScreen();
        System.out.println(ColorConsole.CYAN + "    ██████╗██╗   ██╗██████╗ ███████╗██████╗ ");
        System.out.println("   ██╔════╝╚██╗ ██╔╝██╔══██╗██╔════╝██╔══██╗");
        System.out.println("   ██║      ╚████╔╝ ██████╔╝█████╗  ██████╔╝");
        System.out.println("   ██║       ╚██╔╝  ██╔══██╗██╔════╝██╔══██╗");
        System.out.println("   ╚██████╗   ██║   ██████╔╝███████╗██║  ██║");
        System.out.println("    ╚═════╝   ╚═╝   ╚═════╝ ╚══════╝╚═╝  ╚═╝" + ColorConsole.RESET);
        System.out.println(ColorConsole.YELLOW + "          MANAGEMENT SYSTEM - DangTyler" + ColorConsole.RESET);
        System.out.println("----------------------------------------------------------");
        System.out.println(" [1] Đăng nhập");
        System.out.println(" [2] Đăng ký thành viên");
        System.out.println(" [0] Thoát hệ thống");
        System.out.print(ColorConsole.GREEN + " Lựa chọn: " + ColorConsole.RESET);
        return Integer.parseInt(scanner.nextLine());
    }

//    public void showLoginForm() {
//        ColorConsole.printHeader("ĐĂNG NHẬP HỆ THỐNG");
//        System.out.print("Username: ");
//        String user = scanner.nextLine();
//        System.out.print("Password: ");
//        String pass = scanner.nextLine();
//        System.out.println("----------------------------------------------------------");
//        System.out.println(ColorConsole.YELLOW + "(X) Đang xác thực..." + ColorConsole.RESET);
//    }
//
//    public void showRegisterForm() {
//        ColorConsole.printHeader("ĐĂNG KÝ HỆ THỐNG");
//        System.out.print("Username: ");
//        String user = scanner.nextLine();
//        System.out.print("Password: ");
//        String pass = scanner.nextLine();
//        System.out.println("----------------------------------------------------------");
//        System.out.println(ColorConsole.YELLOW + "(X) Đang xác thực..." + ColorConsole.RESET);
//    }
}


