package com.cyber.controller.impl;

import com.cyber.controller.StaffController;
import com.cyber.dao.BookingDAO;
import com.cyber.dao.impl.BookingDAOImpl;
import com.cyber.dao.OrderDAO;
import com.cyber.dao.impl.OrderDAOImpl;
import com.cyber.model.Booking;
import com.cyber.model.Order;
import com.cyber.model.PC;
import com.cyber.service.PCService;
import com.cyber.service.impl.PCServiceImpl;
import com.cyber.model.User;
import com.cyber.util.ColorConsole;
import com.cyber.util.InputInteger;
import com.cyber.view.StaffView;

import java.util.List;
import java.util.Scanner;

public class StaffControllerImpl implements StaffController {
    Scanner scanner = new Scanner(System.in);
    StaffView staffView = new StaffView();
    private final BookingDAO bookingDAO = new BookingDAOImpl();
    private final OrderDAO orderDAO = new OrderDAOImpl();
    private final PCService pcService = new PCServiceImpl();

    @Override
    public void handleWorkspace(User staff) {
        boolean isOpen = true;
        while (isOpen) {
            try{
                staffView.showStaffDashboard(staff);
                int choice = InputInteger.readInt(scanner);

                switch (choice){
                    case 1:
                        List<Booking> pBookings = bookingDAO.getPendingBookings();
                        staffView.displayPendingBookings(pBookings);
                        int bPcId = InputInteger.readInt(scanner);
                        if (bPcId != 0) {
                            if (bookingDAO.confirmBooking(bPcId)) {
                                staffView.showMessage("Xác nhận mở máy khách đến thành công!", true);
                            } else {
                                staffView.showMessage("Xác nhận thất bại (Không tìm thấy yêu cầu chờ kích hoạt rải rác)!", false);
                            }
                        }
                        break;
                    case 2:
                        List<Order> pOrders = orderDAO.getPendingOrPreparingOrders();
                        staffView.displayOrderWorkflow(pOrders);
                        int orderId = InputInteger.readInt(scanner);
                        if (orderId != 0) {
                            if (orderDAO.processOrder(orderId)) {
                                staffView.showMessage("Cập nhật quy trình đẩy thức ăn/nước uống thành công!", true);
                            } else {
                                staffView.showMessage("Cập nhật thất bại (Mã ID Order lỗi hoặc trượt đơn)!", false);
                            }
                        }
                        break;
                    case 3:
                        List<PC> allPcs = pcService.getAllPCs();
                        staffView.displayPCStatusUpdate(allPcs);
                        int tPcId = InputInteger.readInt(scanner);
                        if (tPcId != 0) {
                            if (pcService.toggleMaintenance(tPcId)) {
                                staffView.showMessage("Đã khóa/mở khóa bảo trì máy trạm PC ID " + tPcId, true);
                            } else {
                                staffView.showMessage("Fail: Không thao tác được với máy này lúc này!", false);
                            }
                        }
                        break;
                    case 0:
                        isOpen = false;
                        break;
                    default:
                        System.out.println(ColorConsole.RED + "Lựa chọn không hợp lệ!" + ColorConsole.RESET);
                }
            }catch (NumberFormatException e){
                System.out.println(ColorConsole.RED + "Lỗi: Vui lòng chỉ nhập số!" + ColorConsole.RESET);
            }catch (Exception e){
                System.out.println(ColorConsole.RED + "Đã xảy ra lỗi hệ thống: " + e.getMessage() + ColorConsole.RESET);
            }
        }
    }
}
