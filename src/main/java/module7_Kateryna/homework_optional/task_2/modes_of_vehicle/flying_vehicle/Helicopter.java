package module7_Kateryna.homework_optional.task_2.modes_of_vehicle.flying_vehicle;

import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.FlyingVehicle;

public class Helicopter extends FlyingVehicle {
    private int weight;
    private int maxHeight;

    public Helicopter(int passengers, int weight, int maxHeight) {
        super(passengers);
        this.weight = weight;
        this.maxHeight = maxHeight;
    }

    @Override
    public void fly() {
        System.out.println("The helicopter is flying can reach a maximum height of " + maxHeight + " meters");
    }

    @Override
    public void land() {
        System.out.println("The helicopter is landing and his "
                + weight + " kg weight is helping to land safely");
    }
}
