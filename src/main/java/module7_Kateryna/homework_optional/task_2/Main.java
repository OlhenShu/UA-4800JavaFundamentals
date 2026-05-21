package module7_Kateryna.homework_optional.task_2;

import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.flying_vehicle.Helicopter;
import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.flying_vehicle.Plane;
import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.ground_vehicle.Bus;
import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.ground_vehicle.Car;
import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.ground_vehicle.Motorcycle;
import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.water_wehicle.Boat;
import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.water_wehicle.Liner;

public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Boat(4, 3),
                new Car(5, "BMW"),
                new Plane(200, 10000),
                new Liner(350, 6),
                new Motorcycle(2, 280),
                new Helicopter(6, 500, 9000),
                new Bus(45, "'Overseas Highway'")
        };

        for (Vehicle vehicle : vehicles) {
            switch (vehicle) {
                case Boat boat -> boat.isSailing();
                case Car car -> car.drive();
                case Plane plane -> {
                    plane.fly();
                    plane.land();
                }
                case Liner liner -> liner.isSailing();
                case Motorcycle motorcycle -> motorcycle.drive();
                case Helicopter helicopter -> {
                    helicopter.fly();
                    helicopter.land();
                }
                case Bus bus -> bus.drive();
                default -> throw new IllegalArgumentException("Unexpected value: " + vehicle);
            }
        }
    }
}