import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.LinkedList;
import java.util.List;

public class UserManager {
    private List<User> userList = new LinkedList<>();

    public List<User> getUserList() {
        return userList;
    }

    public void saveToFile() throws IOException {
        Path path = Paths.get("D:/users.txt");
        List<String> lines = new LinkedList<>();
        for (User user : userList) {
            lines.add(user.getName() + "," + user.getCity());
        }
        Files.write(path, lines, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public void loadFromFile() throws IOException {
        Path path = Paths.get("D:/users.txt");
        userList.clear();

        if (!Files.exists(path)) {
            return;
        }

        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }
            String[] parts = line.split(",", 2);
            if (parts.length >= 2) {
                User user = new User();
                user.setName(parts[0].trim());
                user.setCity(parts[1].trim());
                userList.add(user);
            }
        }
    }

    public void addUser() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Введите имя пользователя: ");
        String username = scanner.nextLine();
        System.out.println("Введите город пользователя: ");
        String userCity = scanner.nextLine();

        User user = new User();
        user.setName(username);
        user.setCity(userCity);
        userList.add(user);
    }
}
