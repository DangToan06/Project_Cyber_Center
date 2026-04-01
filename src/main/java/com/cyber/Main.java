package com.cyber;

import com.cyber.controller.AdminController;
import com.cyber.controller.AuthController;
import com.cyber.controller.CustomerController;
import com.cyber.controller.StaffController;
import com.cyber.controller.impl.AdminControllerImpl;
import com.cyber.controller.impl.AuthControllerImpl;
import com.cyber.controller.impl.CustomerControllerImpl;
import com.cyber.controller.impl.StaffControllerImpl;
import com.cyber.model.User;
import com.cyber.util.ColorConsole;
import com.cyber.view.AuthView;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        AuthView authView = new AuthView();

        AuthController authController = new AuthControllerImpl();
        AdminController adminController = new AdminControllerImpl();
        StaffController staffController = new StaffControllerImpl();
        CustomerController customerController = new CustomerControllerImpl();

        boolean isRunning = true;
        while (isRunning) {
            try {
                int choice = authView.showMainMenu();
                switch (choice) {
                    case 1:
                        User loggedInUser = authController.login(sc);
                        if (loggedInUser != null) {
                            handleUserRouting(loggedInUser,adminController , staffController, customerController);
                        }
                        break;
                    case 2:
                        boolean registeredUsers = authController.signup(sc);
                        if (registeredUsers) {
                            System.out.println(ColorConsole.GREEN + "Đăng ký tài khoản thành công đang chuyển sang trang đăng nhập" + ColorConsole.RESET);
                            Thread.sleep(1000);
                            // Sau khi đăng ký xong sẽ gọi hàm đăng nhập
                            User login = authController.login(sc);
                            if (login != null) {
                                handleUserRouting(login,adminController, staffController, customerController );
                            }
                        }
                        break;
                    case 0:
                        System.out.println(ColorConsole.YELLOW + "Cảm ơn bạn đã sử dụng hệ thống! Tạm biệt." + ColorConsole.RESET);
                        isRunning = false;
                        break;
                    default:
                        System.out.println(ColorConsole.RED + "Lựa chọn không hợp lệ. Vui lòng thử lại!" + ColorConsole.RESET);
                        Thread.sleep(1000);
                }
            }catch (NumberFormatException e){
                System.out.println(ColorConsole.RED + "Lỗi: Vui lòng chỉ nhập số!" + ColorConsole.RESET);
            }catch (Exception e){
                System.out.println(ColorConsole.RED + "Đã xảy ra lỗi hệ thống: " + e.getMessage() + ColorConsole.RESET);
            }
        }
        sc.close();
    }

//    Chuyên hướng người dùng theo quyền
    private static void handleUserRouting(User user, AdminController admin,  StaffController staffController, CustomerController customerController) {
        switch (user.getRole()) {
            case ADMIN:
                admin.handleWorkspace(user);
                break;
            case STAFF:
                staffController.handleWorkspace(user);
                break;
            case CUSTOMER:
                customerController.handleWorkspace(user);
                break;
            default:
                System.out.println(ColorConsole.RED + "Lỗi: Vai trò người dùng không xác định!" + ColorConsole.RESET);
        }
    }
}

