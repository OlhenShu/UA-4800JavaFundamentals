package module7_Kateryna.homework_optional.task_2.modes_of_vehicle.ground_vehicle;

import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.GroundVehicle;

public class Motorcycle extends GroundVehicle {
    private int maxSpeed;

    public Motorcycle(int passengers, int maxSpeed) {
        super(passengers);
        this.maxSpeed = maxSpeed;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    @Override
    public void drive() {
        System.out.println("The motorcycle is driving at a maximum speed of " + maxSpeed + " km/h");
    }
}
