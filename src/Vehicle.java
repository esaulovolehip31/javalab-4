import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {
    private int maxSeats;
    private List<T> passengers;

    public Vehicle(int maxSeats) {
        this.maxSeats = maxSeats;
        this.passengers = new ArrayList<>();
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public void board(T passenger) throws VehicleFullException {
        if (passengers.size() >= maxSeats) {
            throw new VehicleFullException("Вільних місць немає для " + passenger);
        }
        passengers.add(passenger);
        System.out.println(passenger + " сів у " + this.getClass().getSimpleName());
    }
}