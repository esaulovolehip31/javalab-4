import java.util.ArrayList;
import java.util.List;

public class Road {
    // Wildcard (? extends Human) дозволяє зберігати різні типи машин
    public List<Vehicle<? extends Human>> carsInRoad = new ArrayList<>();

    public int getCountOfHumans() {
        int totalHumans = 0;
        for (Vehicle<? extends Human> vehicle : carsInRoad) {
            totalHumans += vehicle.getOccupiedSeats();
        }
        return totalHumans;
    }

    public void addCarToRoad(Vehicle<? extends Human> vehicle) {
        carsInRoad.add(vehicle);
        System.out.println("На дорогу виїхав: " + vehicle.getClass().getSimpleName());
    }
}
