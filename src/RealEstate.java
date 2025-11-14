public class RealEstate implements PropertyInterface {
    protected String city;
    protected double price;
    protected int sqm;
    protected double numberOfRooms;
    protected Genre genre;

    public RealEstate(String city, double price, int sqm, double numberOfRooms, Genre genre) {
        this.city = city;
        this.price = price;
        this.sqm = sqm;
        this.numberOfRooms = numberOfRooms;
        this.genre = genre;
    }

    public void makeDiscount(int percentage) {
        this.price = this.price * (1 - (percentage / 100.0));
    }

    public int getTotalPrice() {
        double multiplier = 1.0;
        switch(city) {
            case "Budapest":
                multiplier = 1.3; break;
            case "Debrecen":
                multiplier = 1.2; break;
            case "Nyíregyháza":
                multiplier = 1.15; break;
        }
        return (int)Math.round(price * sqm * multiplier);
    }

    public double averageSqmPerRoom() {
        if (numberOfRooms == 0) return 0;
        return ((double)sqm) / numberOfRooms;
    }

    @Override
    public String toString() {
        return String.format(
                "City: %s, Price per sqm: %.2f, Sqm: %d, Rooms: %.2f, Genre: %s, TotalPrice: %d, AvgSqm/Room: %.2f",
                city, price, sqm, numberOfRooms, genre, getTotalPrice(), averageSqmPerRoom());
    }
}
