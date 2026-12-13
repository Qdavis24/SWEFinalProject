package Customer;

import Equipment.Equipment;
import Transaction.Transaction;
import User.User;

import java.util.ArrayList;

public class Customer {
    private int id;
    private User user;

    public Customer(User user) {
        this.user = user;
    }

    public Customer(int id, User user) {
        this.id = id;
        this.user = user;
    }

    public void setId(int id) {
        if (id <= 0) throw new IllegalArgumentException("Primary Key is invalid");
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }


}
