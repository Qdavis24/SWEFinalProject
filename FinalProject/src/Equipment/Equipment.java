package Equipment;

public class Equipment {
    private String name;
    private int quantityAvailable;

    public boolean available(){
        return quantityAvailable > 0;
    }
}
