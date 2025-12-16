public class Main {
    public static void main(String[] args) {
        // Створюємо людей
        Human ordinaryGuy = new Human("Василь");
        Firefighter fireman = new Firefighter("Петро (Пожежник)");
        PoliceOfficer cop = new PoliceOfficer("Іван (Поліцейський)");

        // Тест Таксі
        Taxi taxi = new Taxi(2);
        try {
            taxi.board(ordinaryGuy);
            taxi.board(fireman);
        } catch (VehicleFullException e) {
            System.err.println(e.getMessage());
        }

        // Тест Поліцейської машини
        PoliceCar policeCar = new PoliceCar(3);
        try {
            policeCar.board(cop);
            // policeCar.board(ordinaryGuy); // Це не скомпілюється
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Тест Дороги
        Road road = new Road();
        road.addCarToRoad(taxi);
        road.addCarToRoad(policeCar);

        System.out.println("Всього людей на дорозі: " + road.getCountOfHumans());
    }
}