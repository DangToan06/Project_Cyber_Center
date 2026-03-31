package com.cyber.controller.impl;

import com.cyber.controller.StaffController;
import com.cyber.model.User;
import com.cyber.util.ColorConsole;
import com.cyber.util.InputInteger;
import com.cyber.view.StaffView;

import java.util.Scanner;

public class StaffControllerImpl implements StaffController {
    Scanner scanner = new Scanner(System.in);
    StaffView staffView = new StaffView();

    @Override
    public void handleWorkspace(User staff) {
        boolean isOpen = true;
        while (isOpen) {
            try{
                staffView.showStaffDashboard(staff);
                int choice = InputInteger.readInt(scanner);

                switch (choice){
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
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
