package util;

import exception.ValidationException;

import java.util.Locale;
import java.util.Scanner;

public final class InputUtils {
    // Static property: Scanner dùng chung
    private static final Scanner SCANNER = new Scanner(System.in);

    private InputUtils() {}

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine();
    }

    public static int readMenuChoice(String prompt, int min, int max) {
        while (true) {
            String raw = readLine(prompt).trim();
            try {
                int choice = Integer.parseInt(raw);
                if (choice < min || choice > max) {
                    System.out.println("Vui lòng nhập số trong khoảng " + min + " đến " + max + ".");
                    continue;
                }
                return choice;
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số hợp lệ.");
            }
        }
    }

    public static int readIntRange(String prompt, int minExclusive, int maxExclusive) {
        while (true) {
            String raw = readLine(prompt).trim();
            try {
                int v = Integer.parseInt(raw);
                if (v <= minExclusive || v >= maxExclusive) {
                    System.out.println("Giá trị phải > " + minExclusive + " và < " + maxExclusive + ".");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }

    public static String readNonEmpty(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s != null && !s.trim().isEmpty()) {
                return s.trim();
            }
            System.out.println("Không được để trống. Vui lòng nhập lại.");
        }
    }

    public static String readId(String prompt) {
        while (true) {
            String id = readNonEmpty(prompt).toUpperCase(Locale.ROOT);
            try {
                Validator.validateIdFormat(id);
                return id;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String readFullName(String prompt) {
        while (true) {
            String name = readNonEmpty(prompt);
            try {
                Validator.validateFullName(name);
                return name;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String readPhone(String prompt) {
        while (true) {
            String phone = readNonEmpty(prompt);
            try {
                Validator.validatePhone(phone);
                return phone;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String readEmail(String prompt) {
        while (true) {
            String email = readNonEmpty(prompt);
            try {
                Validator.validateEmail(email);
                return email;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String readAddress(String prompt) {
        while (true) {
            String address = readNonEmpty(prompt);
            try {
                Validator.validateAddress(address);
                return address;
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static boolean readYesNo(String prompt) {
        while (true) {
            String s = readLine(prompt).trim().toLowerCase(Locale.ROOT);
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Vui lòng nhập Y/N.");
        }
    }
}
