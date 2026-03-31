package com.cyber.view;

import com.cyber.model.PC;
import com.cyber.model.Product;
import com.cyber.model.User;
import com.cyber.util.ColorConsole;

import java.util.List;
import java.util.Scanner;

public class CustomerView {
    private Scanner scanner = new Scanner(System.in);

    public void showCustomerDashboard(User customer) {
        ColorConsole.clearScreen();
        System.out.println(ColorConsole.BLUE + "==================== [ CUSTOMER CENTER ] ====================" + ColorConsole.RESET);
        System.out.println(" Xin chào: " + ColorConsole.WHITE_BOLD + customer.getFullName() + ColorConsole.RESET);
        System.out.println(" Số dư hiện tại: " + ColorConsole.GREEN + String.format("%,.0f VND", customer.getBalance()) + ColorConsole.RESET);
        System.out.println("-------------------------------------------------------------");
        System.out.println(" [1] XEM & ĐẶT MÁY TRẠM");
        System.out.println(" [2] GỌI ĐỒ ĂN / THỨC UỐNG");
        System.out.println(" [3] LỊCH SỬ GIAO DỊCH & SỬ DỤNG");
        System.out.println(" [4] NẠP TIỀN VÀO TÀI KHOẢN");
        System.out.println(" [0] Đăng xuất");
        System.out.println("-------------------------------------------------------------");
        System.out.print(ColorConsole.GREEN + "Lựa chọn của bạn: " + ColorConsole.RESET);
    }

    public void displayAvailablePCs(List<PC> pcs) {
        ColorConsole.printHeader("DANH SÁCH MÁY CÒN TRỐNG");
        System.out.printf(ColorConsole.CYAN + "| %-4s | %-15s | %-12s | %-12s |\n" + ColorConsole.RESET,
                "ID", "Tên Máy", "Khu Vực", "Giá/Giờ");
        System.out.println("-------------------------------------------------------------");

        if (pcs.isEmpty()) {
            System.out.println(ColorConsole.RED + "      Hiện tại không còn máy nào trống! Vui lòng đợi." + ColorConsole.RESET);
        } else {
            for (PC pc : pcs) {
                System.out.printf("| %-4d | %-15s | %-12s | %-12s |\n",
                        pc.getPcId(), pc.getPcName(), pc.getZoneId(), String.format("12.0")); // chỉnh lại là: pc.getZoneName(), String.format("%,.0f", pc.getPricePerHour())
            }
        }
        System.out.println("-------------------------------------------------------------");
        System.out.println(" [ID] Đặt máy ngay  |  [0] Quay lại");
        System.out.print(ColorConsole.GREEN + "Nhập ID máy hoặc 0: " + ColorConsole.RESET);
    }

    public void displayFoodMenu(List<Product> products) {
        ColorConsole.printHeader("MENU DỊCH VỤ F&B");
        System.out.printf(ColorConsole.YELLOW + "| %-4s | %-20s | %-10s | %-8s |\n" + ColorConsole.RESET,
                "ID", "Tên Món", "Giá Bán", "Còn Lại");
        System.out.println("-------------------------------------------------------------");

        for (Product p : products) {
            String stockStatus = (p.getStockQuantity() > 0) ? String.valueOf(p.getStockQuantity()) : ColorConsole.RED + "HẾT HÀNG" + ColorConsole.RESET;
            System.out.printf("| %-4d | %-20s | %-10s | %-8s |\n",
                    p.getProductId(), p.getProductName(), String.format("%,.0f", p.getPrice()), stockStatus);
        }
        System.out.println("-------------------------------------------------------------");
        System.out.println(" [ID] Chọn món ngay  |  [0] Quay lại");
        System.out.print(ColorConsole.GREEN + "Nhập ID món hoặc 0: " + ColorConsole.RESET);
    }

    public int inputBookingHours() {
        System.out.print(ColorConsole.YELLOW + "Bạn dự kiến chơi trong bao nhiêu giờ? " + ColorConsole.RESET);
        return Integer.parseInt(scanner.nextLine());
    }

    public int inputProductQuantity() {
        System.out.print(ColorConsole.YELLOW + "Số lượng bạn muốn đặt: " + ColorConsole.RESET);
        return Integer.parseInt(scanner.nextLine());
    }

    public void showMessage(String message, boolean isSuccess) {
        if (isSuccess) {
            System.out.println(ColorConsole.GREEN + "(✓) " + message + ColorConsole.RESET);
        } else {
            System.out.println(ColorConsole.RED + "(X) " + message + ColorConsole.RESET);
        }
        System.out.println("Bấm Enter để tiếp tục...");
        scanner.nextLine();
    }
}
