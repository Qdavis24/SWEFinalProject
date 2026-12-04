package Equipment;

public class Equipment {
    private String name;
    private int quantityAvailable;

    public Equipment(String name, int quantityAvailable) {
        this.name = name;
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
