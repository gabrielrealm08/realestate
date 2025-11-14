import java.io.*;
import java.util.*;

public class RealEstateAgent {
    private static TreeSet<RealEstate> properties = new TreeSet<>(Comparator.comparing(RealEstate::getTotalPrice));
    public static void main(String[] args) {
        loadFromFile("realestates.txt");

        // Output results to console and file
        try (PrintWriter out = new PrintWriter(new FileWriter("outputRealEstate.txt"))) {
            // 1. Average square meter price
            double avgSqmPrice = properties.stream().mapToDouble(p -> p.price).average().orElse(0);
            String line1 = "Average sqm price: " + avgSqmPrice;
            System.out.println(line1); out.println(line1);

            // 2. Cheapest property price
            int minPrice = properties.stream().mapToInt(RealEstate::getTotalPrice).min().orElse(0);
            String line2 = "Cheapest property price: " + minPrice;
            System.out.println(line2); out.println(line2);

            // 3. Average sqm/room of the most expensive Budapest apartment
            Optional<RealEstate> maxBp = properties.stream()
                    .filter(p -> p.city.equals("Budapest"))
                    .max(Comparator.comparing(RealEstate::getTotalPrice));
            String line3 = maxBp.isPresent()
                    ? "Avg sqm/room of the most expensive BP apt: " + maxBp.get().averageSqmPerRoom()
                    : "No Budapest property";
            System.out.println(line3); out.println(line3);

            // 4. Total price of all properties
            int total = properties.stream().mapToInt(RealEstate::getTotalPrice).sum();
            String line4 = "Total price of all properties: " + total;
            System.out.println(line4); out.println(line4);

            // 5. List of condominiums under avg total price
            int avgTotalPrice = (int) properties.stream().mapToInt(RealEstate::getTotalPrice).average().orElse(0);
            String line5 = "Condos under avg price:";
            System.out.println(line5); out.println(line5);
            for (RealEstate p : properties) {
                if (p.genre == Genre.CONDOMINIUM && p.getTotalPrice() <= avgTotalPrice) {
                    String row = p.toString();
                    System.out.println(" - " + row); out.println(" - " + row);
                }
            }

            // 6. Repeat average sqm price (possibly typo in the task?)
            String line6 = "Average sqm price again: " + avgSqmPrice;
            System.out.println(line6); out.println(line6);

            // 7. Repeat total price
            String line7 = "Total price again: " + total;
            System.out.println(line7); out.println(line7);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void loadFromFile(String fileName) {
        try (Scanner sc = new Scanner(new File(fileName))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split("#");

                if (parts[0].equalsIgnoreCase("REALESTATE")) {
                    // Format: REALESTATE#city#price#sqm#rooms#genre
                    properties.add(new RealEstate(
                            parts[1],
                            Double.parseDouble(parts[2]),
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            Genre.valueOf(parts[5])
                    ));
                } else if (parts[0].equalsIgnoreCase("PANEL")) {
                    // Format: PANEL#city#price#sqm#rooms#genre#floor#isInsulated
                    properties.add(new Panel(
                            parts[1],
                            Double.parseDouble(parts[2]),
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            Genre.valueOf(parts[5]),
                            Integer.parseInt(parts[6]),
                            parts[7].equalsIgnoreCase("yes")
                    ));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found, using fallback data!");
            // you can hardcode data here or input via console
        }
    }
}
