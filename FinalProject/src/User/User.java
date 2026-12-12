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
