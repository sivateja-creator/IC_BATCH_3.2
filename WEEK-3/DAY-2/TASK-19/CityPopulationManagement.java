import java.util.*;

public class CityPopulationManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeMap<String, Long> cities = new TreeMap<>();

        int choice;

        do {
            System.out.println("\n===== CITY POPULATION MANAGEMENT =====");
            System.out.println("1. Add City");
            System.out.println("2. Update Population");
            System.out.println("3. Display Cities Alphabetically");
            System.out.println("4. Find Highest Population City");
            System.out.println("5. Display Cities Above 10 Lakh");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter City Name: ");
                    String city = sc.nextLine().trim();

                    if (cities.containsKey(city)) {
                        System.out.println("City Already Exists!");
                    } else {
                        System.out.print("Enter Population: ");
                        long population = sc.nextLong();

                        if (city.isEmpty() || population < 0) {
                            System.out.println("Invalid City Details!");
                        } else {
                            cities.put(city, population);
                            System.out.println("City Added Successfully!");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter City Name: ");
                    String updateCity = sc.nextLine().trim();

                    if (cities.containsKey(updateCity)) {
                        System.out.print("Enter New Population: ");
                        long newPopulation = sc.nextLong();

                        if (newPopulation >= 0) {
                            cities.put(updateCity, newPopulation);
                            System.out.println("Population Updated Successfully!");
                        } else {
                            System.out.println("Invalid Population!");
                        }
                    } else {
                        System.out.println("City Not Found!");
                    }
                    break;

                case 3:
                    if (cities.isEmpty()) {
                        System.out.println("No City Records Available!");
                    } else {
                        System.out.println("\n===== CITIES IN ALPHABETICAL ORDER =====");

                        for (Map.Entry<String, Long> entry : cities.entrySet()) {
                            System.out.println(entry.getKey() + " - " + entry.getValue());
                        }
                    }
                    break;

                case 4:
                    if (cities.isEmpty()) {
                        System.out.println("No City Records Available!");
                    } else {
                        String highestCity = "";
                        long highestPopulation = -1;

                        for (String name : cities.keySet()) {
                            if (cities.get(name) > highestPopulation) {
                                highestPopulation = cities.get(name);
                                highestCity = name;
                            }
                        }

                        System.out.println("Highest Population City: " + highestCity);
                        System.out.println("Population: " + highestPopulation);
                    }
                    break;

                case 5:
                    boolean found = false;

                    System.out.println("\n===== CITIES ABOVE 10 LAKH =====");

                    for (String name : cities.keySet()) {
                        if (cities.get(name) > 1000000) {
                            System.out.println(name + " - " + cities.get(name));
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Cities Found Above 10 Lakh!");
                    }
                    break;

                case 6:
                    System.out.println("City Population Management Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}