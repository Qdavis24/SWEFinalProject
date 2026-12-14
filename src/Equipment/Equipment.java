package Equipment;

public class Equipment {
    public Equipment(String name, int quantityAvailable) {
        setName(name);
        setQuantityAvailable(quantityAvailable);
    }

    public Equipment(int id, String name, int quantityAvailable){
        this.id = id;
        setName(name);
        setQuantityAvailable(quantityAvailable);
    }
    private int id;
    private String name;
    private int quantityAvailable;

    // getters
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getQuantityAvailable() {
        return quantityAvailable;
    }

    // setters
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id must be positive for equipment");
        }
        if (this.id != 0){
            throw new IllegalArgumentException("Id should not be reassigned for equipment");
        }
        this.id = id;
    }

    public void setName(String name) {
        if (name == null || name.equals("")){
            throw new IllegalArgumentException("Name must not be null or empty string for equipment");
        }
        this.name = name;
    }

    public void setQuantityAvailable(int quantityAvailable) {
        if (quantityAvailable<0){
            throw new IllegalArgumentException("Quantity available should not be below zero for equipment");
        }
        this.quantityAvailable = quantityAvailable;
    }

    public boolean available(){
        return quantityAvailable > 0;
    }

    @Override
    public String toString() {
        return name + ": " + quantityAvailable + " available units";
    }
}
