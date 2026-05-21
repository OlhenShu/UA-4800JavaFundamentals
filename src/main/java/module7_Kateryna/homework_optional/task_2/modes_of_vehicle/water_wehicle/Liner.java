package module7_Kateryna.homework_optional.task_2.modes_of_vehicle.water_wehicle;

import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.WaterVehicle;

public class Liner extends WaterVehicle {
    private int floors;

    public Liner(int passengers, int floors) {
        super(passengers);
        this.floors = floors;
    }

    public int getFloors() {
        return floors;
    }

    public void setFloors(int floors) {
        this.floors = floors;
    }

    @Override
    public void isSailing() {
        System.out.println("The liner (floors: " + floors + ") is sailing with "
                + getPassengers() + " passengers on board");
    }
}
