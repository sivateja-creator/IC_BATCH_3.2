public class Car extends Vehicle {

    public Car(int id, String name, double rent, String availability) {
        super(id, name, rent, availability);
    }

    @Override
    public double calculateRent(int days) {
        return getRentPerDay() * days;
    }
}