package sqlConsoleApp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://postgres:5432/company_db";
        String user = "postgres";
        String password = "postgres";

        // Попробуем также получить из переменных окружения
        String envUrl = System.getenv("DB_URL");
        String envUser = System.getenv("DB_USER");
        String envPassword = System.getenv("DB_PASSWORD");

        if (envUrl != null && !envUrl.isEmpty()) {
            url = envUrl;
        }
        if (envUser != null && !envUser.isEmpty()) {
            user = envUser;
        }
        if (envPassword != null && !envPassword.isEmpty()) {
            password = envPassword;
        }

        System.out.println("Connecting to database...");
        System.out.println("URL: " + url);
        System.out.println("User: " + user);

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected successfully!");

            String sql = "SELECT * FROM employees ORDER BY id";

            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(sql)) {

                System.out.println("\n=== Employee List ===");
                System.out.println("ID | Full Name | Position | Birth Date | Email");
                System.out.println("---|-----------|----------|------------|-------");

                while (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    String fullName = resultSet.getString("full_name");
                    String position = resultSet.getString("position");
                    String birthDate = resultSet.getDate("birth_date").toString();
                    String email = resultSet.getString("email");

                    System.out.printf("%-3d| %-25s| %-15s| %-12s| %s%n",
                            id, fullName, position, birthDate, email);
                }

                System.out.println("\nQuery completed successfully!");

            } catch (Exception e) {
                System.err.println("Error executing query: " + e.getMessage());
                e.printStackTrace();
            }

        } catch (Exception e) {
            System.err.println("Connection failed: " + e.getMessage());
            System.err.println("Make sure PostgreSQL container is running and accessible");

            // Подождать немного и попробовать снова (полезно при старте контейнеров)
            try {
                System.out.println("Waiting 5 seconds and retrying...");
                Thread.sleep(5000);

                // Вторая попытка
                try (Connection connection = DriverManager.getConnection(url, user, password)) {
                    System.out.println("Connected on retry!");

                    try (Statement statement = connection.createStatement();
                         ResultSet resultSet = statement.executeQuery("SELECT * FROM employees")) {

                        System.out.println("\n=== Employee List ===");
                        while (resultSet.next()) {
                            System.out.printf("ID: %d, Name: %s, Position: %s, Birth: %s, Email: %s%n",
                                    resultSet.getInt("id"),
                                    resultSet.getString("full_name"),
                                    resultSet.getString("position"),
                                    resultSet.getDate("birth_date"),
                                    resultSet.getString("email"));
                        }
                    }
                }
            } catch (Exception ex) {
                System.err.println("Retry also failed: " + ex.getMessage());
                System.exit(1);
            }
        }
    }
}