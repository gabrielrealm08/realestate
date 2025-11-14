public class Panel extends RealEstate implements PanelInterface {
    private int floor;
    private boolean isInsulated;

    public Panel(String city, double price, int sqm, double numberOfRooms, Genre genre, int floor, boolean isInsulated) {
        super(city, price, sqm, numberOfRooms, genre);
        this.floor = floor;
        this.isInsulated = isInsulated;
    }

    @Override
    public int getTotalPrice() {
        double base = super.getTotalPrice();
        double multiplier = 1.0;
        if (floor == 0 || floor == 1 || floor == 2) multiplier += 0.05;
        if (floor == 10) multiplier -= 0.05;
        if (isInsulated) multiplier += 0.05;
        return (int)Math.round(base * multiplier);
    }

    @Override
    public boolean hasSameAmount(RealEstate other) {
        return this.getTotalPrice() == other.getTotalPrice();
    }

    @Override
    public int roomPrice() {
        if (numberOfRooms == 0) return 0;
        return (int)Math.round((price * sqm) / numberOfRooms);
    }

    @Override
    public String toString() {
        return super.toString() +
                String.format(", Floor: %d, Insulated: %s", floor, isInsulated ? "yes" : "no");
    }
}