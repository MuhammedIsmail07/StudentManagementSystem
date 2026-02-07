import java.io.*;

public class AuthService {

    private static final String FILE_NAME = "users.txt";

    public static User login(String username, String password) {

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data[0].equals(username) && data[1].equals(password)) {
                    return new User(data[0], data[1], data[2]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading users file.");
        }
        return null;
    }
}
