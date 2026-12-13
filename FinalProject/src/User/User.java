package User;

public class User {
    public static enum Role {
        ADMIN,
        REGULAR
    }
    private int id;
    private String username;
    private String password;
    private Role role;

    public User(String username, String password, Role role){
        this.role = role;
        this.username = username;
        this.password = password;
    }

    public User(int id, String username, String password, Role role){
        this.id = id;
        this.role = role;
        this.password = password;
        this.username = username;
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

    public void setPassword(String password) {
        if (password == null || password.equals("")){
            throw new IllegalArgumentException("Password must not be empty");
        }
        this.password = password;
    }

    public String getPassword() {
        return password;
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
