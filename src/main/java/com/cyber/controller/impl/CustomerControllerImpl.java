package com.cyber.controller.impl;

import com.cyber.controller.CustomerController;
import com.cyber.model.User;
import com.cyber.util.ColorConsole;
import com.cyber.util.InputInteger;
import com.cyber.view.CustomerView;

import java.util.Scanner;


public class CustomerControllerImpl implements CustomerController {
    Scanner scanner = new Scanner(System.in);
    CustomerView customerView = new CustomerView();


    @Override
    public void handleWorkspace(User customer) {
        boolean isOpen = true;
        while (isOpen) {
            try{
                customerView.showCustomerDashboard(customer);
                int choice = InputInteger.readInt(scanner);
                switch (choice) {
                    case 1:
                        handleBooking(customer);
                        break;
                    case 2:
                        handleOrdering(customer);
                        break;
                    case  3:
                        handleHistory(customer);
                        break;
                    case  4:
                        handleDeposit(customer);
                        break;
                    case 0:
                        System.out.println(ColorConsole.YELLOW + "Cảm ơn bạn đã sử dụng hệ thống! Tạm biệt." + ColorConsole.RESET);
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

    @Override
    public void handleBooking(User customer) {

    }

    @Override
    public void handleOrdering(User customer) {

    }

    @Override
    public void handleDeposit(User customer) {

    }

    @Override
    public void handleHistory(User customer) {

    }
}
