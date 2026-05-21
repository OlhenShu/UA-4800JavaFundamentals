package module7_Kateryna.homework_optional.task_2.modes_of_vehicle.flying_vehicle;

import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.FlyingVehicle;

public class Plane extends FlyingVehicle {
    private int maxDistance;

    public Plane(int passengers, int maxDistance) {
        super(passengers);
        this.maxDistance = maxDistance;
    }

    public int getMaxDistance() {
        return maxDistance;
    }

    public void setMaxDistance(int maxDistance) {
        this.maxDistance = maxDistance;
    }

    @Override
    public void fly() {
        System.out.println("The plane is flying with " + getPassengers()
                + " passengers and can cover a maximum distance of " + maxDistance + " kilometers");
    }

    @Override
    public void land() {
        System.out.println("The plane with " + getPassengers() + " passengers is landing");
    }
}
