public class Truck extends Vehicle {

    public Truck(int id, String name, double rent, String availability) {
        super(id, name, rent, availability);
    }

    @Override
    public double calculateRent(int days) {
        return getRentPerDay() * days * 2;
    }
}