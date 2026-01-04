import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ChatApp {
    private static List<Message> messageHistory = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            String sender = scanner.nextLine();
            if (sender.equalsIgnoreCase("exit")) break;

            System.out.println("Nhập nội dung tin nhắn:");
            String content = scanner.nextLine();

            // Lưu trữ tin nhắn
            messageHistory.add(new Message(sender, content));

            System.out.println("Nhập 'history' để xem lịch sử, 'filter' để lọc theo người gửi, hoặc 'date' để lọc theo ngày:");
            String option = scanner.nextLine();

            switch (option.toLowerCase()) {
                case "history":
                    showHistory();
                    break;
                case "filter":
                    filterBySender();
                    break;
                case "date":
                    filterByDate();
                    break;
                default:
                    System.out.println("Tiếp tục gửi tin nhắn...");
            }
        }
    }

    // Chức năng 4: Xem lịch sử chat
    private static void showHistory() {
        System.out.println("Lịch sử chat:");
        messageHistory.forEach(System.out::println);
    }

    // Chức năng 5: Lọc theo người gửi (Dùng Streams)
    private static void filterBySender() {
        System.out.println("Nhập tên người gửi để lọc:");
        String name = scanner.nextLine();
        List<Message> filtered = messageHistory.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(name))
                .collect(Collectors.toList());

        System.out.println("Tin nhắn từ " + name + ":");
        filtered.forEach(System.out::println);
    }

    // Chức năng 6 & 7: Lọc theo ngày và Xử lý ngoại lệ
    private static void filterByDate() {
        System.out.println("Nhập ngày (dd-MM-yyyy):");
        String dateStr = scanner.nextLine();
        try {
            LocalDate targetDate = LocalDate.parse(dateStr, dateFormatter);

            List<Message> filtered = messageHistory.stream()
                    .filter(m -> m.getTimestamp().toLocalDate().equals(targetDate))
                    .collect(Collectors.toList());

            System.out.println("Tin nhắn trong ngày " + dateStr + ":");
            if (filtered.isEmpty()) System.out.println("Không có tin nhắn nào.");
            else filtered.forEach(System.out::println);

        } catch (DateTimeParseException e) {
            System.out.println("Lỗi: Định dạng ngày không hợp lệ! Vui lòng dùng dd-MM-yyyy.");
        }
    }
}