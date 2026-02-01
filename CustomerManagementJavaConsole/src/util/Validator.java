package util;

import exception.ValidationException;

import java.util.regex.Pattern;

public final class Validator {
    // Static properties: regex patterns
    public static final Pattern ID_PATTERN = Pattern.compile("^C\\d{3,10}$");
    public static final Pattern PHONE_PATTERN = Pattern.compile("^(0|\\+84)\\d{9,10}$");
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private Validator() {}

    // Static methods: validate
    public static void validateIdFormat(String id) throws ValidationException {
        if (id == null || id.trim().isEmpty()) {
            throw new ValidationException("ID không được để trống.");
        }
        if (!ID_PATTERN.matcher(id.trim()).matches()) {
            throw new ValidationException("ID không đúng format. Ví dụ hợp lệ: C001, C000123 (C + 3-10 chữ số).");
        }
    }

    public static void validateFullName(String fullName) throws ValidationException {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new ValidationException("Họ tên không được để trống.");
        }
        if (fullName.trim().length() > 50) {
            throw new ValidationException("Họ tên không được quá 50 ký tự.");
        }
    }

    public static void validateAge(int age) throws ValidationException {
        if (age <= 6 || age >= 100) {
            throw new ValidationException("Tuổi phải > 6 và < 100 (7..99).");
        }
    }

    public static void validatePhone(String phone) throws ValidationException {
        if (phone == null || phone.trim().isEmpty()) {
            throw new ValidationException("Số điện thoại không được để trống.");
        }
        if (!PHONE_PATTERN.matcher(phone.trim()).matches()) {
            throw new ValidationException("Số điện thoại phải đúng 10 chữ số (vd: 0912345678).");
        }
    }

    public static void validateEmail(String email) throws ValidationException {
        if (email == null || email.trim().isEmpty()) {
            throw new ValidationException("Email không được để trống.");
        }
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw new ValidationException("Email không đúng định dạng. Ví dụ: abc@gmail.com");
        }
    }

    public static void validateAddress(String address) throws ValidationException {
        if (address == null || address.trim().isEmpty()) {
            throw new ValidationException("Địa chỉ không được bỏ qua.");
        }
    }
}
