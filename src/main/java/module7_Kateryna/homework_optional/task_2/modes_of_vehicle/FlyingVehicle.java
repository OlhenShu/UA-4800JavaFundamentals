package module7_Kateryna.homework_optional.task_2.modes_of_vehicle;

import module7_Kateryna.homework_optional.task_2.Passengers;
import module7_Kateryna.homework_optional.task_2.Vehicle;

public abstract class FlyingVehicle extends Passengers implements Vehicle {

    public FlyingVehicle(int passengers) {
        super(passengers);
    }

    public abstract void fly();

    public abstract void land();
}
