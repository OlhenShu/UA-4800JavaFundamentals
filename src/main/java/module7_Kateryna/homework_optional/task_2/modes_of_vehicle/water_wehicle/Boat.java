package module7_Kateryna.homework_optional.task_2.modes_of_vehicle.water_wehicle;

import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.WaterVehicle;

public class Boat extends WaterVehicle {
    private int volume;

    public Boat(int passengers, int volume) {
        super(passengers);
        this.volume = volume;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    @Override
    public void isSailing() {
        System.out.println("The boat (volume: " + volume + " cubic meters) is sailing with "
                + getPassengers() + " passengers on board");
    }
}
