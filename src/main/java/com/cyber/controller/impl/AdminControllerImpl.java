package com.cyber.controller.impl;

import com.cyber.controller.AdminController;
import com.cyber.enums.Category;
import com.cyber.model.PC;
import com.cyber.model.Product;
import com.cyber.model.User;
import com.cyber.service.AuthService;
import com.cyber.service.PCService;
import com.cyber.service.ProductService;
import com.cyber.service.impl.AuthServiceImpl;
import com.cyber.service.impl.PCServiceImpl;
import com.cyber.service.impl.ProductServiceImpl;
import com.cyber.service.UserService;
import com.cyber.service.impl.UserServiceImpl;
import com.cyber.dao.TransactionDAO;
import com.cyber.dao.impl.TransactionDAOImpl;
import com.cyber.util.ColorConsole;
import com.cyber.util.InputInteger;
import com.cyber.view.AdminView;

import java.util.List;
import java.util.Scanner;

public class AdminControllerImpl implements AdminController {
    private final Scanner scanner = new Scanner(System.in);
    AdminView adminView = new AdminView();
    PCService pcService = new PCServiceImpl();
    ProductService productService = new ProductServiceImpl();
    UserService userService = new UserServiceImpl();
    TransactionDAO transactionDAO = new TransactionDAOImpl();

    @Override
    public void handleWorkspace(User admin) {
        boolean isOpen = true;
        while (isOpen) {
            try{
                adminView.showAdminDashboard(admin.getFullName());
                int choice = InputInteger.readInt(scanner);
                switch (choice) {
                    case 1:
                        handlePCManagement();
                        break;
                    case 2:
                        handleMenuManagement();
                        break;
                    case 3:
                        handleAccountManagement();
                        break;
                    case 4:
                        handleRevenueReport();
                        break;
                    case 0:
                        System.out.println(ColorConsole.YELLOW + "Cảm ơn bạn đã sử dụng hệ thống! Tạm biệt." + ColorConsole.RESET);
                        isOpen = false;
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
    }

    @Override
    public void handlePCManagement() {
        boolean back = false;
        while (!back) {
            try {
                List<PC> pcs = pcService.getAllPCs();
                adminView.showPCManagement(pcs);
                int choice = InputInteger.readInt(scanner);
                switch (choice) {
                    case 1:
                        System.out.print("Tên máy mới (VD: PC-20): ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Chọn Zone ID (1: Standard, 2: VIP, 3: Stream): ");
                        int zoneId = Integer.parseInt(scanner.nextLine());
                        System.out.println("Nhập cấu hình cho máy: ");
                        String configuration = scanner.nextLine().trim();
                        if (pcService.addPC(name, zoneId, configuration)){
                            adminView.showMessage("Thêm máy trạm thành công!", true);
                        }else {
                            adminView.showMessage("Thêm máy trạm thất bại!", false);
                        }

                        break;
                    case 2:
                        System.out.print("Nhập ID máy cần sửa: ");
                        int editId = Integer.parseInt(scanner.nextLine());

                        PC oldPC = pcService.getPCById(editId);
                        System.out.println(ColorConsole.CYAN + "--- Thông tin cũ: " + oldPC.getPcName() + " | " + oldPC.getConfiguration() + " ---" + ColorConsole.RESET);

                        System.out.print("Tên mới (Enter để giữ cũ): ");
                        String newName = scanner.nextLine();
                        if(!newName.isEmpty()) oldPC.setPcName(newName);

                        System.out.print("Cấu hình mới (Enter để giữ cũ): ");
                        String newConf = scanner.nextLine();
                        if(!newConf.isEmpty()) oldPC.setConfiguration(newConf);

                        System.out.print("Cập nhật trạng thái (AVAILABLE/IN_USE/MAINTENANCE/BOOKED) (Enter để giữ cũ): ");
                        String newStatus = scanner.nextLine().trim().toUpperCase();
                        if(!newStatus.isEmpty()) {
                            try {
                                oldPC.setStatus(com.cyber.enums.StatusPC.valueOf(newStatus));
                            } catch (IllegalArgumentException e) {
                                System.out.println(ColorConsole.RED + "Trạng thái không hợp lệ, giữ nguyên trạng thái cũ!" + ColorConsole.RESET);
                            }
                        }

                        pcService.updatePc(oldPC);
                        System.out.println(ColorConsole.GREEN + "(✓) Cập nhật thành công!" + ColorConsole.RESET);
                        break;
                    case 3:
                        System.out.print("Nhập ID máy cần xóa: ");
                        int id_pc = Integer.parseInt(scanner.nextLine());
                        PC pcDel =  pcService.getPCById(id_pc);
                        System.out.print(ColorConsole.RED + "Bạn có chắc chắn muốn xóa máy " + pcDel.getPcName() + "? (Y/N): " + ColorConsole.RESET);
                        String confirm = scanner.nextLine();

                        if(confirm.equalsIgnoreCase("Y")){
                            pcService.deletePC(id_pc);
                            adminView.showMessage("Đã xóa máy trạm khỏi hệ thống!", true);
                        }else {
                            System.out.println(ColorConsole.YELLOW + "Đã hủy lệnh xóa." + ColorConsole.RESET);
                        }
                        break;
                    case 0:
                        back = true;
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
    }

    @Override
    public void handleMenuManagement() {
        boolean back = false;
        while (!back) {
            List<Product> products = productService.getAll();
            adminView.showFoodMenuManagement(products); // Hiển thị bảng

            System.out.println(ColorConsole.YELLOW + "\n[1] Thêm món  [2] Sửa món  [3] Xóa món  [0] Quay lại" + ColorConsole.RESET);
            System.out.print("Chọn: ");
            String action = scanner.nextLine();

            try {
                switch (action) {
                    case "1":
                        Product p = new Product();
                        System.out.print("Tên món: "); p.setProductName(scanner.nextLine());
                        System.out.print("Mô tả: "); p.setDescription(scanner.nextLine());
                        System.out.print("Giá bán: "); p.setPrice(Double.parseDouble(scanner.nextLine()));
                        System.out.print("Tồn kho ban đầu: "); p.setStockQuantity(Integer.parseInt(scanner.nextLine()));
                        System.out.print("Loại (FOOD/DRINK/CARD): "); p.setCategory(Category.valueOf(scanner.nextLine()));

                        productService.addProduct(p);
                        System.out.println(ColorConsole.GREEN + "(✓) Thêm dịch vụ thành công!" + ColorConsole.RESET);
                        break;

                    case "2":
                        System.out.print("Nhập ID món cần sửa: ");
                        int editId = Integer.parseInt(scanner.nextLine());
                        Product oldP = productService.getById(editId);

                        System.out.println(ColorConsole.CYAN + "--- Hiện tại: " + oldP.getProductName() + " | Giá: " + oldP.getPrice() + " | Kho: " + oldP.getStockQuantity() + " ---" + ColorConsole.RESET);

                        System.out.print("Giá mới (Enter để giữ cũ): ");
                        String newPrice = scanner.nextLine();
                        if(!newPrice.isEmpty()) oldP.setPrice(Double.parseDouble(newPrice));

                        System.out.print("Số lượng kho mới (Enter để giữ cũ): ");
                        String newStock = scanner.nextLine();
                        if(!newStock.isEmpty()) oldP.setStockQuantity(Integer.parseInt(newStock));

                        productService.updateProduct(oldP);
                        System.out.println(ColorConsole.GREEN + "(✓) Cập nhật dịch vụ thành công!" + ColorConsole.RESET);
                        break;

                    case "3":
                        System.out.print("Nhập ID món muốn xóa: ");
                        int delId = Integer.parseInt(scanner.nextLine());
                        Product pDel = productService.getById(delId); // Check tồn tại

                        System.out.print(ColorConsole.RED + "Xác nhận xóa món '" + pDel.getProductName() + "'? (Y/N): " + ColorConsole.RESET);
                        if (scanner.nextLine().equalsIgnoreCase("Y")) {
                            productService.deleteProduct(delId);
                            System.out.println(ColorConsole.GREEN + "(✓) Đã xóa món khỏi Menu!" + ColorConsole.RESET);
                        } else {
                            System.out.println(ColorConsole.YELLOW + "Hủy thao tác xóa." + ColorConsole.RESET);
                        }
                        break;

                    case "0": back = true; break;
                }
            } catch (Exception e) {
                System.out.println(ColorConsole.RED + "(!) Lỗi: " + e.getMessage() + ColorConsole.RESET);
            }
            System.out.println("Nhấn Enter để tiếp tục...");
            scanner.nextLine();
        }
    }

    @Override
    public void handleAccountManagement() {
        boolean back = false;
        while (!back) {
            List<User> users = userService.getAllUsers();
            adminView.showAccountManagement(users);

            String action = scanner.nextLine();

            try {
                switch (action) {
                    case "1":
                        User u = new User();
                        System.out.print("Tên đăng nhập: "); u.setUsername(scanner.nextLine());
                        System.out.print("Mật khẩu: "); u.setPasswordHash(scanner.nextLine());
                        System.out.print("Họ tên: "); u.setFullName(scanner.nextLine());
                        System.out.print("Số điện thoại: "); u.setPhone(scanner.nextLine());
                        System.out.print("Vai trò (ADMIN/STAFF/CUSTOMER): "); u.setRole(com.cyber.enums.Role.valueOf(scanner.nextLine().toUpperCase()));
                        System.out.print("Số dư ban đầu: "); u.setBalance(new java.math.BigDecimal(scanner.nextLine()));

                        if (userService.addUser(u)) {
                            System.out.println(ColorConsole.GREEN + "(✓) Thêm tài khoản thành công!" + ColorConsole.RESET);
                        } else {
                            System.out.println(ColorConsole.RED + "(X) Thêm tài khoản thất bại!" + ColorConsole.RESET);
                        }
                        break;

                    case "2":
                        System.out.print("Nhập ID tài khoản cần sửa: ");
                        int editId = Integer.parseInt(scanner.nextLine());
                        User oldU = userService.getUserById(editId);
                        
                        if (oldU == null) {
                            System.out.println(ColorConsole.RED + "Tài khoản không tồn tại!" + ColorConsole.RESET);
                            break;
                        }

                        System.out.println(ColorConsole.CYAN + "--- Hiện tại: " + oldU.getUsername() + " | " + oldU.getFullName() + " | " + oldU.getRole() + " ---" + ColorConsole.RESET);

                        System.out.print("Mật khẩu mới (Enter để giữ cũ): ");
                        String newPw = scanner.nextLine();
                        if(!newPw.isEmpty()) oldU.setPasswordHash(newPw);

                        System.out.print("Họ tên mới (Enter để giữ cũ): ");
                        String newName = scanner.nextLine();
                        if(!newName.isEmpty()) oldU.setFullName(newName);
                        
                        System.out.print("SĐT mới (Enter để giữ cũ): ");
                        String newPhone = scanner.nextLine();
                        if(!newPhone.isEmpty()) oldU.setPhone(newPhone);
                        
                        System.out.print("Vai trò mới (Enter để giữ cũ): ");
                        String newRole = scanner.nextLine();
                        if(!newRole.isEmpty()) oldU.setRole(com.cyber.enums.Role.valueOf(newRole.toUpperCase()));
                        
                        System.out.print("Số dư mới (Enter để giữ cũ): ");
                        String newBalance = scanner.nextLine();
                        if(!newBalance.isEmpty()) oldU.setBalance(new java.math.BigDecimal(newBalance));

                        if (userService.updateUser(oldU)) {
                            System.out.println(ColorConsole.GREEN + "(✓) Cập nhật tài khoản thành công!" + ColorConsole.RESET);
                        } else {
                            System.out.println(ColorConsole.RED + "(X) Cập nhật thất bại!" + ColorConsole.RESET);
                        }
                        break;

                    case "3":
                        System.out.print("Nhập ID tài khoản muốn xóa: ");
                        int delId = Integer.parseInt(scanner.nextLine());
                        User uDel = userService.getUserById(delId); 

                        if (uDel == null) {
                            System.out.println(ColorConsole.RED + "Tài khoản không tồn tại!" + ColorConsole.RESET);
                            break;
                        }

                        System.out.print(ColorConsole.RED + "Xác nhận xóa tài khoản '" + uDel.getUsername() + "'? (Y/N): " + ColorConsole.RESET);
                        if (scanner.nextLine().equalsIgnoreCase("Y")) {
                            if (userService.deleteUser(delId)) {
                                System.out.println(ColorConsole.GREEN + "(✓) Đã xóa tài khoản khỏi hệ thống!" + ColorConsole.RESET);
                            }
                        } else {
                            System.out.println(ColorConsole.YELLOW + "Hủy thao tác xóa." + ColorConsole.RESET);
                        }
                        break;

                    case "0": back = true; break;
                }
            } catch (Exception e) {
                System.out.println(ColorConsole.RED + "(!) Lỗi dữ liệu nhập: " + e.getMessage() + ColorConsole.RESET);
            }
            if(!back) {
                System.out.println("Nhấn Enter để tiếp tục...");
                scanner.nextLine();
            }
        }
    }

    @Override
    public void handleRevenueReport() {
        double totalPC = transactionDAO.getTotalRevenue("Đặt máy");
        double totalFB = transactionDAO.getTotalRevenue("Đặt đồ ăn");
        adminView.showRevenueReport(totalPC, totalFB);
    }
}
