import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class UsersApp extends Application {
    private static ArrayList<User> users = new ArrayList<>();
    private static Stage loginStage;

    public static ArrayList<User> loadUsersFromFile(String fileName) {
        ArrayList<User> usersList = new ArrayList<>();
        File inputfile = new File(fileName);
        if (!inputfile.exists()) {
            return usersList; // Return empty list if file isn't present during testing
        }
        try (Scanner reader = new Scanner(inputfile)) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+");
                if (parts.length != 2) {
                    System.err.println(line);
                    System.err.println("Please enter a valid Email as username");
                    continue;
                }
                try {
                    User user = new User(parts[0], parts[1]);
                    usersList.add(user);
                } catch (IllegalArgumentException e) {
                    System.err.println(line);
                    System.err.println(e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Could not open users.txt");
        }
        return usersList;
    }

    public static boolean isValidLogin(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public static void openWelcomeWindow() {
        try {
            Parent root = FXMLLoader.load(UsersApp.class.getResource("Welcome.fxml"));
            Scene welcomeScene = new Scene(root, 300, 180);
            Stage welcomeStage = new Stage();
            welcomeStage.setTitle("Welcome");
            welcomeStage.setScene(welcomeScene);
            welcomeStage.setOnCloseRequest(UsersApp::closeApplication);
            welcomeStage.show();
            if (loginStage != null) {
                loginStage.hide();
            }
        } catch (Exception e) {
            System.out.println("Could not open welcome window: " + e.getMessage());
        }
    }

    private static void closeApplication(WindowEvent event) {
        Platform.exit();
        System.exit(0);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        users = loadUsersFromFile("users.txt");
        Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
        Scene scene = new Scene(root, 360, 260);
        loginStage = primaryStage;
        primaryStage.setTitle("Login");
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(UsersApp::closeApplication);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}