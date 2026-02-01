package app;

import exception.DataAccessException;
import exception.DuplicateIdException;
import exception.NotFoundException;
import exception.ValidationException;
import model.Customer;
import model.CustomerType;
import repository.FileCustomerRepository;
import service.CustomerService;
import service.CustomerServiceImpl;
import util.InputUtils;

import java.util.List;
import java.util.Locale;

public class Main {

    private final CustomerService service;

    public Main(CustomerService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        Locale.setDefault(new Locale("vi", "VN"));

        CustomerService service = new CustomerServiceImpl(new FileCustomerRepository());
        Main app = new Main(service);

        try {
            service.load();
        } catch (DataAccessException e) {
            System.out.println("Không thể load dữ liệu từ file. Chương trình vẫn chạy với danh sách trống.");
        }

        app.runMenu();
    }

    private void runMenu() {
        while (true) {
            printMenu();
            int choice = InputUtils.readMenuChoice("Chọn chức năng: ", 0, 8);

            switch (choice) {
                case 1:
                    System.out.println("Bạn đã chọn: Thêm khách hàng");
                    handleAdd();
                    break;
                case 2:
                    System.out.println("Bạn đã chọn: Hiển thị danh sách");
                    handleDisplay();
                    break;
                case 3:
                    System.out.println("Bạn đã chọn: Tìm kiếm theo ID / Tên");
                    handleSearch();
                    break;
                case 4:
                    System.out.println("Bạn đã chọn: Sắp xếp theo Tên / Tuổi");
                    handleSort();
                    break;
                case 5:
                    System.out.println("Bạn đã chọn: Cập nhật khách hàng");
                    handleUpdate();
                    break;
                case 6:
                    System.out.println("Bạn đã chọn: Xóa khách hàng");
                    handleDelete();
                    break;
                case 7:
                    System.out.println("Bạn đã chọn: Lưu dữ liệu ra file");
                    handleSave();
                    break;
                case 8:
                    System.out.println("Bạn đã chọn: Đọc lại dữ liệu từ file (reload)");
                    handleReload();
                    break;
                case 0:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    return;
                default:
                    // never happens due to validation
                    break;
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("====================================");
        System.out.println("   QUẢN LÝ KHÁCH HÀNG - JAVA CONSOLE ");
        System.out.println("====================================");
        System.out.println("1. Thêm khách hàng");
        System.out.println("2. Hiển thị danh sách");
        System.out.println("3. Tìm theo ID / Tên");
        System.out.println("4. Sắp xếp theo Tên / Tuổi");
        System.out.println("5. Cập nhật khách hàng");
        System.out.println("6. Xóa khách hàng");
        System.out.println("7. Lưu dữ liệu ra file");
        System.out.println("8. Reload dữ liệu từ file");
        System.out.println("0. Thoát");
    }

    private void handleAdd() {
        while (true) {
            try {
                String id = readUniqueId();
                String name = InputUtils.readFullName("Nhập họ tên (<= 50 ký tự): ");
                int age = InputUtils.readIntRange("Nhập tuổi (7..99): ", 6, 100);
                String phone = InputUtils.readPhone("Nhập số điện thoại (10 số): ");
                String email = InputUtils.readEmail("Nhập email: ");
                String address = InputUtils.readAddress("Nhập địa chỉ: ");
                CustomerType type = readCustomerType();

                Customer c = new Customer(id, name, age, phone, email, address, type);
                service.add(c);
                System.out.println("✅ Thêm khách hàng thành công!");
                return;
            } catch (DuplicateIdException e) {
                System.out.println("❌ " + e.getMessage());
            } catch (ValidationException e) {
                System.out.println("❌ Dữ liệu không hợp lệ: " + e.getMessage());
            } catch (DataAccessException e) {
                System.out.println("❌ Lỗi file: " + e.getMessage());
                // vẫn cho phép nhập lại, nhưng thường lỗi file sẽ không tự hết
                boolean retry = InputUtils.readYesNo("Bạn có muốn thử lại? (Y/N): ");
                if (!retry) return;
            }
        }
    }

    private String readUniqueId() {
        while (true) {
            String id = InputUtils.readId("Nhập ID (C + 3-10 chữ số, vd C001): ");
            // kiểm tra trùng id ngay lúc nhập
            boolean exists = false;
            for (Customer c : service.getAll()) {
                if (c.getId().equalsIgnoreCase(id)) {
                    exists = true;
                    break;
                }
            }
            if (exists) {
                System.out.println("ID đã tồn tại. Vui lòng nhập ID khác.");
                continue;
            }
            return id;
        }
    }

    private CustomerType readCustomerType() {
        while (true) {
            System.out.println("Chọn loại khách hàng:");
            System.out.println("1. REGULAR");
            System.out.println("2. VIP");
            int ch = InputUtils.readMenuChoice("Chọn (1-2): ", 1, 2);
            return (ch == 1) ? CustomerType.REGULAR : CustomerType.VIP;
        }
    }

    private void handleDisplay() {
        List<Customer> list = service.getAll();
        if (list.isEmpty()) {
            System.out.println("(Danh sách trống)");
            return;
        }
        System.out.println("----- Danh sách khách hàng -----");
        int i = 1;
        for (Customer c : list) {
            System.out.println((i++) + ". " + c.toDisplayString());
        }
    }

    private void handleSearch() {
        while (true) {
            System.out.println("1. Tìm theo ID");
            System.out.println("2. Tìm theo Tên (chứa từ khóa)");
            System.out.println("0. Quay lại");
            int ch = InputUtils.readMenuChoice("Chọn: ", 0, 2);

            if (ch == 0) return;

            if (ch == 1) {
                String id = InputUtils.readId("Nhập ID cần tìm: ");
                try {
                    Customer c = service.findById(id);
                    System.out.println("✅ Tìm thấy: " + c.toDisplayString());
                    return;
                } catch (NotFoundException e) {
                    System.out.println("❌ " + e.getMessage());
                    System.out.println("Vui lòng nhập lại.");
                }
            } else {
                String keyword = InputUtils.readNonEmpty("Nhập từ khóa tên: ");
                List<Customer> rs = service.findByName(keyword);
                if (rs.isEmpty()) {
                    System.out.println("❌ Không tìm thấy khách hàng nào phù hợp.");
                    System.out.println("Vui lòng nhập lại từ khóa hoặc chọn 0 để quay lại.");
                } else {
                    System.out.println("✅ Kết quả:");
                    int i = 1;
                    for (Customer c : rs) {
                        System.out.println((i++) + ". " + c.toDisplayString());
                    }
                    return;
                }
            }
        }
    }

    private void handleSort() {
        while (true) {
            System.out.println("1. Sắp xếp theo Tên (A-Z)");
            System.out.println("2. Sắp xếp theo Tuổi (tăng dần)");
            System.out.println("0. Quay lại");
            int ch = InputUtils.readMenuChoice("Chọn: ", 0, 2);
            if (ch == 0) return;

            if (ch == 1) {
                service.sortByNameAsc();
                System.out.println("✅ Đã sắp xếp theo Tên.");
                return;
            } else {
                service.sortByAgeAsc();
                System.out.println("✅ Đã sắp xếp theo Tuổi.");
                return;
            }
        }
    }

    private void handleUpdate() {
        while (true) {
            String id = InputUtils.readId("Nhập ID khách hàng cần cập nhật: ");
            Customer current;
            try {
                current = service.findById(id);
            } catch (NotFoundException e) {
                System.out.println("❌ " + e.getMessage());
                boolean retry = InputUtils.readYesNo("Bạn có muốn nhập lại ID? (Y/N): ");
                if (!retry) return;
                continue;
            }

            System.out.println("Thông tin hiện tại:");
            System.out.println(current.toDisplayString());
            System.out.println("Nhập thông tin mới (Enter để giữ nguyên giá trị cũ).");

            String newName = InputUtils.readLine("Họ tên mới: ").trim();
            if (newName.isEmpty()) newName = current.getFullName();

            String rawAge = InputUtils.readLine("Tuổi mới: ").trim();
            int newAge = current.getAge();
            if (!rawAge.isEmpty()) {
                try {
                    newAge = Integer.parseInt(rawAge);
                } catch (NumberFormatException e) {
                    System.out.println("Tuổi phải là số nguyên. Vui lòng cập nhật lại từ đầu.");
                    continue;
                }
            }

            String newPhone = InputUtils.readLine("SĐT mới: ").trim();
            if (newPhone.isEmpty()) newPhone = current.getPhone();

            String newEmail = InputUtils.readLine("Email mới: ").trim();
            if (newEmail.isEmpty()) newEmail = current.getEmail();

            String newAddress = InputUtils.readLine("Địa chỉ mới: ").trim();
            if (newAddress.isEmpty()) newAddress = current.getAddress();

            CustomerType newType = current.getType();
            boolean changeType = InputUtils.readYesNo("Bạn có muốn đổi loại khách hàng không? (Y/N): ");
            if (changeType) newType = readCustomerType();

            Customer updated = new Customer(current.getId(), newName, newAge, newPhone, newEmail, newAddress, newType);

            try {
                service.update(updated);
                System.out.println("✅ Cập nhật thành công!");
                return;
            } catch (ValidationException e) {
                System.out.println("❌ Dữ liệu không hợp lệ: " + e.getMessage());
                System.out.println("Vui lòng nhập lại thao tác cập nhật.");
            } catch (DuplicateIdException e) {
                System.out.println("❌ " + e.getMessage());
            } catch (NotFoundException e) {
                System.out.println("❌ " + e.getMessage());
            } catch (DataAccessException e) {
                System.out.println("❌ Lỗi file: " + e.getMessage());
                boolean retry = InputUtils.readYesNo("Bạn có muốn thử lại? (Y/N): ");
                if (!retry) return;
            }
        }
    }

    private void handleDelete() {
        while (true) {
            String id = InputUtils.readId("Nhập ID khách hàng cần xóa: ");
            try {
                Customer c = service.findById(id);
                System.out.println("Sẽ xóa: " + c.toDisplayString());
                boolean ok = InputUtils.readYesNo("Xác nhận xóa? (Y/N): ");
                if (!ok) {
                    System.out.println("Đã hủy xóa.");
                    return;
                }
                service.deleteById(id);
                System.out.println("✅ Xóa thành công!");
                return;
            } catch (NotFoundException e) {
                System.out.println("❌ " + e.getMessage());
                boolean retry = InputUtils.readYesNo("Bạn có muốn nhập lại ID? (Y/N): ");
                if (!retry) return;
            } catch (DataAccessException e) {
                System.out.println("❌ Lỗi file: " + e.getMessage());
                boolean retry = InputUtils.readYesNo("Bạn có muốn thử lại? (Y/N): ");
                if (!retry) return;
            }
        }
    }

    private void handleSave() {
        while (true) {
            try {
                service.save();
                System.out.println("✅ Đã lưu dữ liệu ra file.");
                return;
            } catch (DataAccessException e) {
                System.out.println("❌ Lỗi file: " + e.getMessage());
                boolean retry = InputUtils.readYesNo("Bạn có muốn thử lại? (Y/N): ");
                if (!retry) return;
            }
        }
    }

    private void handleReload() {
        while (true) {
            try {
                service.load();
                System.out.println("✅ Đã reload dữ liệu từ file.");
                return;
            } catch (DataAccessException e) {
                System.out.println("❌ Lỗi file: " + e.getMessage());
                boolean retry = InputUtils.readYesNo("Bạn có muốn thử lại? (Y/N): ");
                if (!retry) return;
            }
        }
    }
}
