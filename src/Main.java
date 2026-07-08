import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        UserManager userManager = new UserManager();
        userManager.loadFromFile();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите действие:");
            System.out.println("1 - Добавить пользователя");
            System.out.println("2 - Показать всех пользователей");
            System.out.println("3 - Выход");

            if (!scanner.hasNextInt()) {
                scanner.next();
                continue;
            }
            int answer = scanner.nextInt();
            scanner.nextLine();

            if (answer == 1) {
                userManager.addUser();
                userManager.saveToFile();
            } else if (answer == 2) {
                for (User user : userManager.getUserList()) {
                    System.out.println(user);
                }
            } else if (answer == 3) {
                try {
                    userManager.saveToFile();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("Выход из программы.");
                break;
            }
        }
        scanner.close();
    }
}
