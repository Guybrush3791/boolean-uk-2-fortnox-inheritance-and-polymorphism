package booleanuk.inheritance;

import java.util.ArrayList;
import java.util.List;

public class VehicleManager {

    // HAS-A
    private List<Vehicle> vehicles;

    public VehicleManager() {

        vehicles = new ArrayList<>();
    }

    public void add(Vehicle vehicle) {

        vehicles.add(vehicle);
    }
}
