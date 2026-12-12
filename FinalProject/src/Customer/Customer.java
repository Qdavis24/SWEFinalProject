package Customer;

import Equipment.Equipment;
import Transaction.Transaction;
import User.User;

import java.util.ArrayList;

public class Customer {
    private User user;

    public Customer(User user){
        this.user = user;
    }

    public User getUser() {
        return user;
    }

}
