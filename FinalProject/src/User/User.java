package User;

public class User {
    public static enum Role {
        ADMIN,
        REGULAR
    }

    public Role getRole() {
        return role;
    }

    public int getId() {
        return id;
    }

    private int id;

    public String getName() {
        return name;
    }

    private String name;
    private Role role;

    public User(String name, Role role){
        this.role = role;
        this.name = name;
    }

    public User(int id, String name, Role role){
        this.role = role;
        this.name = name;
    }

}
