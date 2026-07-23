public class User {
    private String username;
    private String password;

    public User(String username, String password) {
        if (username == null || username.trim().isEmpty() || !username.contains("@")) {
            throw new IllegalArgumentException("Please enter a valid Email as username");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        this.username = username.trim();
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}