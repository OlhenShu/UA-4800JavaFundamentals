package module7_Kateryna.homework_optional.task_2.modes_of_vehicle;

import module7_Kateryna.homework_optional.task_2.Passengers;
import module7_Kateryna.homework_optional.task_2.Vehicle;

public abstract class GroundVehicle extends Passengers implements Vehicle {

    public GroundVehicle(int passengers) {
        super(passengers);
    }

    public abstract void drive();
}
