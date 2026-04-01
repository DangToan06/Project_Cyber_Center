package com.cyber.view;

import com.cyber.model.PC;
import com.cyber.model.Product;
import com.cyber.model.User;
import com.cyber.util.ColorConsole;

import java.util.List;
import java.util.Scanner;


public class AdminView {
    private Scanner scanner = new Scanner(System.in);

    public void showAdminDashboard(String adminName) {
        ColorConsole.clearScreen();
        System.out.println(ColorConsole.PURPLE + "===================== [ QUẢN TRỊ HỆ THỐNG ] =====================" + ColorConsole.RESET);
        System.out.println(" Admin: " + ColorConsole.WHITE_BOLD + adminName + ColorConsole.RESET + " | Quyền hạn: " + ColorConsole.RED + "FULL ACCESS" + ColorConsole.RESET);
        System.out.println("---------------------------------------------------------------");
        System.out.println(" [1] QUẢN LÝ DANH SÁCH MÁY TRẠM (PC)");
        System.out.println(" [2] QUẢN LÝ MENU DỊCH VỤ & KHO (F&B)");
        System.out.println(" [3] QUẢN LÝ TÀI KHOẢN (STAFF/CUSTOMER)");
        System.out.println(" [4] THỐNG KÊ DOANH THU & BÁO CÁO");
        System.out.println(" [0] Đăng xuất");
        System.out.println("---------------------------------------------------------------");
        System.out.print(ColorConsole.GREEN + "Lựa chọn của Admin: " + ColorConsole.RESET);
    }

    public void showPCManagement(List<PC> pcs) {
        ColorConsole.printHeader("QUẢN LÝ DANH SÁCH MÁY TRẠM");
        System.out.printf(ColorConsole.BLUE + "| %-4s | %-15s | %-12s | %-15s |\n" + ColorConsole.RESET,
                "ID", "Tên Máy", "Khu Vực", "Trạng Thái");
        System.out.println("---------------------------------------------------------------");

        if (pcs.isEmpty()) {
            System.out.println("      (Chưa có máy nào được khởi tạo trong hệ thống)");
        } else {
            for (PC pc : pcs) {
                String statusColor = getStatusColor(String.valueOf(pc.getStatus()));
                System.out.printf("| %-4d | %-15s | %-12s | " + statusColor + "%-15s" + ColorConsole.RESET + " |\n",
                        pc.getPcId(), pc.getPcName(), pc.getZoneId(), pc.getStatus());
//                pc.getId(), pc.getName(), pc.getZoneName(), pc.getStatus());
            }
        }
        System.out.println("---------------------------------------------------------------");
        System.out.println(" [1] Thêm máy mới | [2] Cập nhật trạng thái | [3] Xóa máy | [0] Quay lại");
        System.out.print(ColorConsole.GREEN + "Chọn thao tác: " + ColorConsole.RESET);
    }

    public void showFoodMenuManagement(List<Product> products) {
        ColorConsole.printHeader("QUẢN LÝ MENU & KHO HÀNG");
        System.out.printf(ColorConsole.YELLOW + "| %-4s | %-20s | %-12s | %-8s | %-20s | %-10s\n" + ColorConsole.RESET,
                "ID", "Tên Sản Phẩm", "Giá Bán", "Tồn Kho", "Danh Mục", "Mô Tả", "Danh Mục", "Tồn Kho");
        System.out.println("---------------------------------------------------------------");

        for (Product p : products) {
            String stockColor = (p.getStockQuantity() < 10) ? ColorConsole.RED : ColorConsole.RESET;
            System.out.printf("| %-4d | %-20s | %-12s | " + stockColor + "%-8d" + ColorConsole.RESET + " | %-20s | %-10s\n",
                    p.getProductId(), p.getProductName(), String.format("%,.0f", p.getPrice()), p.getStockQuantity(), p.getCategory(), p.getDescription());
        }
        System.out.println("---------------------------------------------------------------");
        System.out.println(" [1] Thêm món mới | [2] Nhập thêm kho | [3] Xóa món | [0] Quay lại");
        System.out.print(ColorConsole.GREEN + "Chọn thao tác: " + ColorConsole.RESET);
    }

    public void showAccountManagement(List<User> users) {
        ColorConsole.printHeader("QUẢN LÝ TÀI KHOẢN HỆ THỐNG");
        System.out.printf(ColorConsole.BLUE + "| %-4s | %-15s | %-20s | %-15s | %-10s | %-12s |\n" + ColorConsole.RESET,
                "ID", "Username", "Họ Tên", "Số Điện Thoại", "Vai Trò", "Số Dư");
        System.out.println("---------------------------------------------------------------------------------------------");

        if (users.isEmpty()) {
            System.out.println("      (Chưa có tài khoản nào được khởi tạo trong hệ thống)");
        } else {
            for (User u : users) {
                String roleColor = u.getRole().name().equals("ADMIN") ? ColorConsole.RED : (u.getRole().name().equals("STAFF") ? ColorConsole.YELLOW : ColorConsole.CYAN);
                System.out.printf("| %-4d | %-15s | %-20s | %-15s | " + roleColor + "%-10s" + ColorConsole.RESET + " | %-12s |\n",
                        u.getUserId(), u.getUsername(), u.getFullName(), 
                        (u.getPhone() != null ? u.getPhone() : "N/A"), 
                        u.getRole().name(), 
                        String.format("%,.0f", u.getBalance()));
            }
        }
        System.out.println("---------------------------------------------------------------------------------------------");
        System.out.println(" [1] Thêm tài khoản | [2] Cập nhật thông tin | [3] Xóa tài khoản | [0] Quay lại");
        System.out.print(ColorConsole.GREEN + "Chọn thao tác: " + ColorConsole.RESET);
    }

    public void showRevenueReport(double totalPC, double totalFB) {
        ColorConsole.printHeader("BÁO CÁO TỔNG QUAN DOANH THU");
        System.out.println(" 1. Doanh thu từ tiền giờ máy: " + ColorConsole.GREEN + String.format("%,.0f VND", totalPC) + ColorConsole.RESET);
        System.out.println(" 2. Doanh thu từ dịch vụ F&B : " + ColorConsole.GREEN + String.format("%,.0f VND", totalFB) + ColorConsole.RESET);
        System.out.println("---------------------------------------------------------------");
        System.out.println(ColorConsole.WHITE_BOLD + " TỔNG CỘNG DOANH THU       : " + ColorConsole.YELLOW + String.format("%,.0f VND", (totalPC + totalFB)) + ColorConsole.RESET);
        System.out.println("---------------------------------------------------------------");
        System.out.println("Nhấn Enter để quay lại Dashboard...");
        scanner.nextLine();
    }

    private String getStatusColor(String status) {
        return switch (status) {
            case "AVAILABLE" -> ColorConsole.GREEN;
            case "IN_USE" -> ColorConsole.BLUE;
            case "MAINTENANCE" -> ColorConsole.RED;
            case "BOOKED" -> ColorConsole.YELLOW;
            default -> ColorConsole.RESET;
        };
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
