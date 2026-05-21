package module7_Kateryna.homework_optional.task_2.modes_of_vehicle.ground_vehicle;

import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.GroundVehicle;

public class Car extends GroundVehicle {
    private String model;

    public Car(int passengers, String model) {
        super(passengers);
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public void drive() {
        System.out.println("The car (model: " + model + ") is driving with " + getPassengers() + " passengers");
    }
}
