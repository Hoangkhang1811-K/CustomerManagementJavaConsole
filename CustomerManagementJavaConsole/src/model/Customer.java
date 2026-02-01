package model;

import config.AppConfig;

public class Customer extends Person implements PipeSerializable {
    private CustomerType type;

    public Customer() {}

    public Customer(String id, String fullName, int age, String phone, String email, String address, CustomerType type) {
        super(id, fullName, age, phone, email, address);
        this.type = type;
    }

    public CustomerType getType() { return type; }
    public void setType(CustomerType type) { this.type = type; }

    @Override
    public String toPipeLine() {
        // Static property AppConfig.DELIMITER
        return id + AppConfig.DELIMITER
                + fullName + AppConfig.DELIMITER
                + age + AppConfig.DELIMITER
                + phone + AppConfig.DELIMITER
                + email + AppConfig.DELIMITER
                + address + AppConfig.DELIMITER
                + type;
    }

    public static Customer fromPipeLine(String line) throws IllegalArgumentException {
        // Static method: parse 1 dòng
        String[] parts = line.split("\\|", -1);
        if (parts.length != 7) {
            throw new IllegalArgumentException("Dòng dữ liệu không hợp lệ: " + line);
        }
        Customer c = new Customer();
        c.id = parts[0].trim();
        c.fullName = parts[1].trim();
        c.age = Integer.parseInt(parts[2].trim());
        c.phone = parts[3].trim();
        c.email = parts[4].trim();
        c.address = parts[5].trim();
        c.type = CustomerType.valueOf(parts[6].trim());
        return c;
    }

    @Override
    public String toDisplayString() {
        return String.format("ID: %s | Tên: %s | Tuổi: %d | SĐT: %s | Email: %s | Địa chỉ: %s | Loại: %s",
                id, fullName, age, phone, email, address, type);
    }

    @Override
    public String toString() {
        return toDisplayString();
    }
}
