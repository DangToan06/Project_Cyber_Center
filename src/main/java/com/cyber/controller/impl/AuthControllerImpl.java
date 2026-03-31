package com.cyber.controller.impl;

import com.cyber.controller.AuthController;
import com.cyber.dao.UserDAO;
import com.cyber.dao.impl.UserDAOImpl;
import com.cyber.exception.AuthenticationException;
import com.cyber.model.User;
import com.cyber.service.AuthService;
import com.cyber.service.impl.AuthServiceImpl;
import com.cyber.util.ColorConsole;

import java.math.BigDecimal;
import java.util.Scanner;

public class AuthControllerImpl implements AuthController {
    private AuthService authService = new AuthServiceImpl();
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public void handleWorkspace(User user) {
        boolean isOpen = true;
        while (isOpen) {

        }
    }

    @Override
    public User login(Scanner scanner) {
        while (true) {
            try {
                System.out.println("\n" + ColorConsole.CYAN + "[ ĐĂNG NHẬP HỆ THỐNG ]" + ColorConsole.RESET);
                System.out.println(ColorConsole.PURPLE + "Nhập [0] để quay lại Menu chính" + ColorConsole.RESET);

                System.out.print(" Username: ");
                String user = scanner.nextLine();
                if (user.equals("0")) return null;

                System.out.print(" Password: ");
                String pass = scanner.nextLine();
                if (pass.equals("0")) return null;

                User loggedInUser = authService.login(user, pass);

                if (loggedInUser != null) {
                    System.out.println(ColorConsole.GREEN + " (✓) Đăng nhập thành công! Chào " + loggedInUser.getUsername() + ColorConsole.RESET);
                    return loggedInUser;
                }

            } catch (AuthenticationException e) {
                System.out.println(ColorConsole.RED + " (X) " + e.getMessage() + ColorConsole.RESET);
                System.out.println("Vui lòng thử lại hoặc nhập 0 để thoát.");
            } catch (Exception e) {
                System.out.println(ColorConsole.RED + " (!) Lỗi hệ thống không xác định: " + e.getMessage() + ColorConsole.RESET);
                return null;
            }
        }
    }

    @Override
    public boolean signup(Scanner scanner) {
        while (true){
            User newUser = new User();
            System.out.println("\n" + ColorConsole.CYAN + "[ ĐĂNG KÝ TÀI KHOẢN ]" + ColorConsole.RESET);

            while (true) {
                System.out.print("Full name " + ColorConsole.RED + "*" + ColorConsole.RESET + ": ");
                String fullName = scanner.nextLine().trim();
                if (!fullName.isEmpty()) {
                    newUser.setFullName(fullName);
                    break;
                }
                System.err.println("\nFull name không được để trống!");
            }

            while (true) {
                System.out.print("Phone number " + ColorConsole.RED + "*" + ColorConsole.RESET + ": ");
                String phoneNumber = scanner.nextLine().trim();
                if (phoneNumber.matches("^[0]\\d{9}$")) {
                    newUser.setPhone(phoneNumber);
                    break;
                }
                System.err.println("\nSố điện thoại không đúng định dạng (10 số, bắt đầu bằng 0)!");
            }

            while (true) {
                System.out.print("Username " + ColorConsole.RED + "*" + ColorConsole.RESET + " (>= 5 ký tự): ");
                String username = scanner.nextLine().trim();
                if (username.length() >= 5) {
                    newUser.setUsername(username);
                    break;
                }
                System.err.println("\nUsername tối thiểu phải có 5 ký tự!");
            }

            while (true) {
                System.out.print("Password " + ColorConsole.RED + "*" + ColorConsole.RESET + " (>= 6 ký tự): ");
                String pass = scanner.nextLine().trim();
                if (pass.length() >= 6) {
                    newUser.setPasswordHash(pass);
                    break;
                }
                System.err.println("\nPassword phải có tối thiểu 6 ký tự!");
            }

            while (true) {
                System.out.print("Balance (Enter to default 0): ");
                String input = scanner.nextLine().trim();
                BigDecimal balance;

                if (input.isEmpty()) {
                    balance = BigDecimal.ZERO;
                } else {
                    try {
                        balance = new BigDecimal(input);
                    } catch (NumberFormatException e) {
                        System.err.println("\nVui lòng nhập một số hợp lệ!");
                        continue;
                    }
                }

                if (balance.compareTo(BigDecimal.ZERO) >= 0) {
                    newUser.setBalance(balance);
                    break;
                }
                System.err.println("\nSố dư tài khoản không được âm!!");
            }

            try {
                if (authService.signup(newUser)) {
                    System.out.println(ColorConsole.GREEN + " ĐĂNG KÝ TÀI KHOẢN THÀNH CÔNG!" + ColorConsole.RESET);
                    return true;
                }
            } catch (Exception e) {
                System.err.println("\n[!] Đăng ký thất bại: " + e.getMessage());
                System.out.println("Vui lòng thử lại với thông tin mới.");
            }
        }
    }
}
