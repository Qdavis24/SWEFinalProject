package Transaction;

import Customer.Customer;
import Equipment.Equipment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private int id;
    private Customer customer;
    private Equipment equipment;

    // https://docs.oracle.com/javase/8/docs/api/java/time/LocalDate.html
    private LocalDate checkoutDate;
    private LocalDate expectedReturnDate;
    private LocalDate returnDate;

    // https://docs.oracle.com/javase/8/docs/api/java/time/format/DateTimeFormatter.html
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.BASIC_ISO_DATE;

    // new checkout: dated today, not returned yet
    public Transaction(Customer customer, Equipment equipment, LocalDate expectedReturnDate) {
        this(0, customer, equipment, LocalDate.now(), expectedReturnDate, null);
    }

    // loaded from the database: returnDate may be null
    public Transaction(int id, Customer customer, Equipment equipment,
                       LocalDate checkoutDate, LocalDate expectedReturnDate, LocalDate returnDate) {
        this.id = id;
        this.customer = customer;
        this.equipment = equipment;
        this.checkoutDate = checkoutDate;
        setExpectedReturnDate(expectedReturnDate);
        this.returnDate = returnDate;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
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

    // setters

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setExpectedReturnDate(LocalDate expectedReturnDate){
        if (LocalDate.now().isAfter(expectedReturnDate)){
            throw new IllegalArgumentException("Expected Return Date cannot be in the past.");
        }
        this.expectedReturnDate = expectedReturnDate;
    }

}
