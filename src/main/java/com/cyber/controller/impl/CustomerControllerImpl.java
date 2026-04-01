package com.cyber.controller.impl;

import com.cyber.controller.CustomerController;
import com.cyber.dto.PcZonesDTO;
import com.cyber.model.PC;
import com.cyber.model.User;
import com.cyber.model.Product;
import com.cyber.model.Booking;
import com.cyber.model.Order;
import com.cyber.service.CustomerService;
import com.cyber.service.PCService;
import com.cyber.service.ProductService;
import com.cyber.service.impl.CustomerServiceImpl;
import com.cyber.service.impl.PCServiceImpl;
import com.cyber.service.impl.ProductServiceImpl;
import com.cyber.util.ColorConsole;
import com.cyber.util.InputInteger;
import com.cyber.view.CustomerView;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;


public class CustomerControllerImpl implements CustomerController {
    Scanner scanner = new Scanner(System.in);
    CustomerView customerView = new CustomerView();
    CustomerService customerService = new CustomerServiceImpl();
    PCService pcService = new PCServiceImpl();
    ProductService productService = new ProductServiceImpl();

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
        List<PcZonesDTO> availablePCs = pcService.getAvailablePCs();
        customerView.displayAvailablePCs(availablePCs);

        int pcId = InputInteger.readInt(scanner);
        if (pcId == 0) return;

        // 2. Tìm máy đã chọn để lấy đơn giá theo khu vực (Zone)
        PcZonesDTO selectedPC = availablePCs.stream()
                .filter(pc -> pc.getId() == pcId)
                .findFirst()
                .orElse(null);

        if (selectedPC == null) {
            customerView.showMessage("Máy không khả dụng!", false);
            return;
        }

        // 3. Nhập số giờ
        int hours = customerView.inputBookingHours();

        // 4. Tính tiền dựa trên giá tiền của Khu vực (Zone) máy đó
        BigDecimal hoursBD = BigDecimal.valueOf(hours);
        BigDecimal totalPriceBD = selectedPC.getPrice_per_hour().multiply(hoursBD);
        double totalPrice = totalPriceBD.doubleValue();

        // 5. Kiểm tra nhanh số dư ở Client trước khi gọi xuống DB (để đỡ tốn tài nguyên)
        if (customer.getBalance().doubleValue() < totalPrice) {
            customerView.showMessage("Số dư không đủ! Vui lòng nạp thêm tiền.", false);
            return;
        }

        // 6. Thực hiện gọi Procedure thông qua Service
        boolean success = customerService.createBooking(customer.getUserId(), pcId, hours, totalPrice);

        if (success) {
            // Cập nhật lại balance của object customer trong bộ nhớ
            BigDecimal newBalance = customer.getBalance().subtract(BigDecimal.valueOf(totalPrice));
            customer.setBalance(newBalance);

            // In hóa đơn
            System.out.println(ColorConsole.CYAN + "\n--- HÓA ĐƠN ĐẶT MÁY THÀNH CÔNG ---" + ColorConsole.RESET);
            System.out.println("Máy: " + selectedPC.getPc_name() + " | Khu vực: " + selectedPC.getZone_name());
            System.out.println("Thời gian: " + hours + " giờ");
            System.out.println("Tổng phí: " + String.format("%,.0f", totalPrice) + " VND");
            System.out.println("Số dư còn lại: " + String.format("%,.0f", newBalance) + " VND");

            customerView.showMessage("Yêu cầu đã được gửi. Vui lòng chờ máy kích hoạt!", true);
        } else {
            customerView.showMessage("Đặt máy thất bại! (Có thể máy vừa bị người khác đặt hoặc lỗi hệ thống)", false);
        }
    }

    @Override
    public void handleOrdering(User customer) {
        List<Product> products = productService.getAll();
        customerView.displayFoodMenu(products);

        int productId = InputInteger.readInt(scanner);
        if (productId == 0) return;

        Product selectedProduct = products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst()
                .orElse(null);

        if (selectedProduct == null) {
            customerView.showMessage("Sản phẩm không hợp lệ!", false);
            return;
        }

        int quantity = customerView.inputProductQuantity();
        if (quantity <= 0) {
            customerView.showMessage("Số lượng phải lớn hơn 0!", false);
            return;
        }

        double totalPrice = selectedProduct.getPrice() * quantity;

        if (customer.getBalance().doubleValue() < totalPrice) {
            customerView.showMessage("Số dư không đủ! Vui lòng nạp thêm tiền.", false);
            return;
        }

        try {
            boolean success = productService.orderProduct(customer.getUserId(), productId, quantity, totalPrice);
            if (success) {
                BigDecimal newBalance = customer.getBalance().subtract(BigDecimal.valueOf(totalPrice));
                customer.setBalance(newBalance);

                System.out.println(ColorConsole.CYAN + "\n--- HÓA ĐƠN GỌI MÓN ---" + ColorConsole.RESET);
                System.out.println("Món: " + selectedProduct.getProductName() + " | Số lượng: " + quantity);
                System.out.println("Tổng tiền: " + String.format("%,.0f", totalPrice) + " VND");
                System.out.println("Số dư còn lại: " + String.format("%,.0f", newBalance) + " VND");

                customerView.showMessage("Đặt món thành công! Vui lòng chờ phục vụ.", true);
            } else {
                customerView.showMessage("Đặt món thất bại!", false);
            }
        } catch (Exception e) {
            System.out.println(ColorConsole.RED + "Đã xảy ra lỗi: " + e.getMessage() + ColorConsole.RESET);
        }
    }

    @Override
    public void handleDeposit(User customer) {
        System.out.println("Nhập số tiền bạn muốn nạp: ");
        try {
            double amount = InputInteger.readDouble(scanner);
            if (amount <= 0) {
                System.out.println(ColorConsole.RED + "Số tiền phải lớn hơn 0!" + ColorConsole.RESET);
                return;
            }

            boolean success = customerService.deposit(customer.getUserId(), amount);
            if (success) {
                customer.setBalance(customer.getBalance().add(BigDecimal.valueOf(amount)));
                System.out.println(ColorConsole.GREEN + "Nạp tiền thành công! Số dư hiện tại: " + customer.getBalance() + ColorConsole.RESET);
            } else {
                System.out.println(ColorConsole.RED + "Nạp tiền thất bại!" + ColorConsole.RESET);
            }
        } catch (NumberFormatException e) {
            System.out.println(ColorConsole.RED + "Vui lòng nhập số hợp lệ!" + ColorConsole.RESET);
        } catch (Exception e) {
            System.out.println(ColorConsole.RED + "Đã xảy ra lỗi: " + e.getMessage() + ColorConsole.RESET);
        }
    }

    @Override
    public void handleHistory(User customer) {
        try {
            List<Booking> bookings = customerService.getBookingHistory(customer.getUserId());
            List<Order> orders = customerService.getOrderHistory(customer.getUserId());
            customerView.showHistory(bookings, orders);
        } catch (Exception e) {
            System.out.println(ColorConsole.RED + "Lỗi khi lấy lịch sử giao dịch: " + e.getMessage() + ColorConsole.RESET);
        }
    }
}
