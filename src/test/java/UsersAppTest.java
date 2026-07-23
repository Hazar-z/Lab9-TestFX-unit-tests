import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxAssert;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.matcher.control.LabeledMatchers;
import org.testfx.matcher.control.TextInputControlMatchers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class UsersAppTest {

    @Start
    private void start(Stage stage) throws Exception {
        // Load users from file before UI starts
        UsersApp.loadUsersFromFile("users.txt");

        Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
        Scene scene = new Scene(root, 408, 357);
        stage.setTitle("Login");
        stage.setScene(scene);
        stage.show();
        stage.toFront();
    }

    // Test 1: Verify fields start empty
    @Test
    void testInitialState(FxRobot robot) {
        FxAssert.verifyThat("#userNameField", TextInputControlMatchers.hasText(""));
        FxAssert.verifyThat("#passwordField", TextInputControlMatchers.hasText(""));
    }

    // Test 2: Typing into text fields works properly
    @Test
    void testTypingInFields(FxRobot robot) {
        robot.clickOn("#userNameField").write("test@haifa.ac.il");
        FxAssert.verifyThat("#userNameField", TextInputControlMatchers.hasText("test@haifa.ac.il"));

        robot.clickOn("#passwordField").write("mySecret123");
        FxAssert.verifyThat("#passwordField", TextInputControlMatchers.hasText("mySecret123"));
    }

    // Test 3: Submitting empty fields triggers error message
    @Test
    void testEmptyFieldsSubmit(FxRobot robot) {
        robot.clickOn("Login"); // Target button by text instead of class
        FxAssert.verifyThat("#errorLabel", LabeledMatchers.hasText("Please enter username and password."));
    }

    // Test 4: Submitting invalid credentials triggers invalid error message
    @Test
    void testInvalidLogin(FxRobot robot) {
        robot.clickOn("#userNameField").write("wrongUser@haifa.ac.il");
        robot.clickOn("#passwordField").write("wrongPassword");
        robot.clickOn("Login");

        FxAssert.verifyThat("#errorLabel", LabeledMatchers.hasText("Invalid username or password."));
    }
}