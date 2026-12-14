package User;

public class User {
    public static enum Role {
        ADMIN,
        REGULAR
    }

    public static void validatePassword(String password){
        if (password == null || password.equals("")){
            throw new IllegalArgumentException("Password must not be empty");
        }
    }
    private int id;
    private String username;
    private String hashedPassword;
    private Role role;

    public User(String username, String hashedPassword, Role role){
        setUsername(username);
        setHashedPassword(hashedPassword);
        this.role = role;
    }

    public User(int id, String username, String hashedPassword, Role role){
        setId(id);
        setUsername(username);
        setHashedPassword(hashedPassword);
        this.role = role;
    }

    public void setId(int id) {
        if (id <= 0){
            throw new IllegalArgumentException("Primary key is not valid");
        }
        this.id = id;
    }

    public void setUsername(String username) {
        if (username == null || username.equals("")){
            throw new IllegalArgumentException("Username must not be empty");
        }
        this.username = username;
    }

    public void setHashedPassword(String hashedPassword) {
        validatePassword(hashedPassword);
        this.hashedPassword = hashedPassword;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }

    public int getId() {
        return id;
    }

}
