package com.cyber.view;

import com.cyber.model.Booking;
import com.cyber.model.Order;
import com.cyber.model.PC;
import com.cyber.model.User;
import com.cyber.util.ColorConsole;

import java.util.List;
import java.util.Scanner;

public class StaffView {
    private Scanner scanner = new Scanner(System.in);

    public void showStaffDashboard(User staff) {
        ColorConsole.clearScreen();
        System.out.println(ColorConsole.PURPLE + "===================== [ STAFF WORKSPACE ] =====================" + ColorConsole.RESET);
        System.out.println(" Nhân viên trực: " + ColorConsole.WHITE_BOLD + staff.getFullName() + ColorConsole.RESET);
        System.out.println(" Trạng thái: " + ColorConsole.GREEN + "Đang hoạt động" + ColorConsole.RESET);
        System.out.println("---------------------------------------------------------------");
        System.out.println(" [1] XÁC NHẬN YÊU CẦU ĐẶT MÁY (BOOKINGS)");
        System.out.println(" [2] CHẾ BIẾN & PHỤC VỤ F&B (ORDERS)");
        System.out.println(" [3] HỖ TRỢ KỸ THUẬT & TRẠNG THÁI MÁY");
        System.out.println(" [0] Đăng xuất");
        System.out.println("---------------------------------------------------------------");
        System.out.print(ColorConsole.GREEN + "Lựa chọn của bạn: " + ColorConsole.RESET);
    }

    public void displayPendingBookings(List<Booking> bookings) {
        ColorConsole.printHeader("YÊU CẦU ĐẶT MÁY CHỜ XÁC NHẬN");
        System.out.printf(ColorConsole.CYAN + "| %-4s | %-15s | %-12s | %-12s |\n" + ColorConsole.RESET,
                "ID", "Khách Hàng", "Máy Trạm", "Thời Gian");
        System.out.println("---------------------------------------------------------------");

        if (bookings.isEmpty()) {
            System.out.println("      (Empty) Hiện không có yêu cầu đặt máy nào.");
        } else {
            for (Booking b : bookings) {
                System.out.printf("| %-4d | %-15s | %-12s | %-12s |\n",
                        b.getPcId(), b.getCustomerId(), b.getPcId(), b.getStartTime());
//                b.getId(), b.getCustomerName(), b.getPcName(), b.getStartTime());
            }
        }
        System.out.println("---------------------------------------------------------------");
        System.out.println(" [ID] Xác nhận khách nhận máy | [0] Quay lại");
        System.out.print(ColorConsole.GREEN + "Nhập ID Booking: " + ColorConsole.RESET);
    }

    public void displayOrderWorkflow(List<Order> orders) {
        ColorConsole.printHeader("TIẾN ĐỘ PHỤC VỤ F&B");
        System.out.printf(ColorConsole.YELLOW + "| %-4s | %-12s | %-10s | %-15s |\n" + ColorConsole.RESET,
                "ID", "Khách/Máy", "Tổng Tiền", "Trạng Thái");
        System.out.println("---------------------------------------------------------------");

        if (orders.isEmpty()) {
            System.out.println("      (Empty) Hiện không có đơn hàng nào cần xử lý.");
        } else {
            for (Order o : orders) {
                String statusColor = o.getStatus().equals("PENDING") ? ColorConsole.RED : ColorConsole.YELLOW;
                System.out.printf("| %-4d | %-12s | %-10s | " + statusColor + "%-15s" + ColorConsole.RESET + " |\n",
                        o.getOrderId(), o.getCustomerId(), String.format("%,.0f", o.getTotalAmount()), o.getStatus());
//                o.getId(), o.getPcName(), String.format("%,.0f", o.getTotalAmount()), o.getStatus());
            }
        }
        System.out.println("---------------------------------------------------------------");
        System.out.println(" [ID] Cập nhật trạng thái đơn (PREPARING -> SERVED) | [0] Quay lại");
        System.out.print(ColorConsole.GREEN + "Nhập ID đơn hàng: " + ColorConsole.RESET);
    }

    public void displayPCStatusUpdate(List<PC> pcs) {
        ColorConsole.printHeader("HỖ TRỢ KỸ THUẬT PHÒNG MÁY");
        System.out.printf("| %-4s | %-15s | %-15s |\n", "ID", "Tên Máy", "Trạng Thái");
        System.out.println("---------------------------------------------------------------");

        for (PC pc : pcs) {
            String statusColor = pc.getStatus().equals("MAINTENANCE") ? ColorConsole.RED : ColorConsole.GREEN;
            System.out.printf("| %-4d | %-15s | " + statusColor + "%-15s" + ColorConsole.RESET + " |\n",
                    pc.getPcId(), pc.getPcName(), pc.getStatus());
        }
        System.out.println("---------------------------------------------------------------");
        System.out.println(" [ID] Báo hỏng/Sửa xong máy | [0] Quay lại");
        System.out.print(ColorConsole.GREEN + "Nhập ID máy: " + ColorConsole.RESET);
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
