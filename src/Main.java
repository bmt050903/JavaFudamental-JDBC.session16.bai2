import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Event> events = new ArrayList<>();
    static DateTimeFormatter formatter =  DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {
        while (true) {
            System.out.println("Nhập tên sự kiện (exit) để thoát: ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Can not enter empty string");
                continue;
            }

            LocalDateTime startDate = inputDate(
                    "Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm):"
            );

            LocalDateTime endDate = inputDate(
                    "Nhập thời gian kết thúc (dd-MM-yyyy HH:mm):"
            );

            Event event = new Event(name, startDate, endDate);
            events.add(event);

            showEvent();

        }
    }

    public static LocalDateTime inputDate(String message) {
        while (true) {
            try {
                System.out.println(message);
                String input = sc.nextLine();

                return LocalDateTime.parse(input, formatter);
            } catch (DateTimeException e) {
                System.out.println("Enter not valid date");
            }
        }
    }

    public static void showEvent() {
        System.out.println("Danh sách sự kiện: ");
        for (Event event : events) {
            System.out.println(event);
        }
    }
}
