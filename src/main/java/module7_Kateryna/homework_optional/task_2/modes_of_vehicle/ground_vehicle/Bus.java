package module7_Kateryna.homework_optional.task_2.modes_of_vehicle.ground_vehicle;

import module7_Kateryna.homework_optional.task_2.modes_of_vehicle.GroundVehicle;

public class Bus extends GroundVehicle {
    private String route;

    public Bus(int passengers, String route) {
        super(passengers);
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    @Override
    public void drive() {
        System.out.println("The bus is driving with " + getPassengers() + " passengers on route " + route);
    }
}
