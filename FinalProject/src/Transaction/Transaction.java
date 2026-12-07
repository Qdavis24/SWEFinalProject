package Transaction;

import Equipment.Equipment;
import User.User;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Date;

public class Transaction {
    private int id;
    private User borrower;
    private Equipment equipment;

    // https://docs.oracle.com/javase/8/docs/api/java/time/LocalDate.html
    private LocalDate checkoutDate;
    private LocalDate expectedReturnDate;
    private LocalDate returnDate;

    // https://docs.oracle.com/javase/8/docs/api/java/time/format/DateTimeFormatter.html
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.BASIC_ISO_DATE;

    // new checkout: dated today, not returned yet
    public Transaction(User borrower, Equipment equipment, LocalDate expectedReturnDate) {
        this(0, borrower, equipment, LocalDate.now(), expectedReturnDate, null);
    }

    // loaded from the database: returnDate may be null
    public Transaction(int id, User borrower, Equipment equipment,
                       LocalDate checkoutDate, LocalDate expectedReturnDate, LocalDate returnDate) {
        this.id = id;
        this.borrower = borrower;
        this.equipment = equipment;
        this.checkoutDate = checkoutDate;
        this.expectedReturnDate = expectedReturnDate;
        this.returnDate = returnDate;
    }

    public int getId() {
        return id;
    }

    public User getBorrower() {
        return borrower;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public LocalDate getExpectedReturnDate() {
        return expectedReturnDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

}
