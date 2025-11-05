import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите номер телефона: ");
        String phone = scanner.nextLine();

        try {
            PhoneNumber.checkPhoneNumber(phone);
            System.out.println("Номер принят!");
        } catch (InvalidPhoneNumberException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
class InvalidPhoneNumberException extends Exception {
    public InvalidPhoneNumberException(String message) {
        super(message);
    }
}
class PhoneNumber {
    public static void checkPhoneNumber(String phoneNumber) throws InvalidPhoneNumberException {
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            throw new InvalidPhoneNumberException("Номер телефона не может быть пустым");
        }

        if (!phoneNumber.matches("\\d+")) {
            throw new InvalidPhoneNumberException("Номер телефона должен содержать только цифры");
        }

        if (phoneNumber.length() != 11) {
            throw new InvalidPhoneNumberException("Номер телефона должен содержать ровно 11 цифр");
        }

        char first = phoneNumber.charAt(0);
        if (first != '7' && first != '8') {
            throw new InvalidPhoneNumberException("Номер телефона должен начинаться с 7 или 8");
        }
    }
}