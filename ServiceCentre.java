import java.util.ArrayList;

public class ServiceCentre {

    private ArrayList<Vehicle> vehicles;

    // Constructor
    public ServiceCentre() {
        vehicles = new ArrayList<>();
    }

    // Register a vehicle
    public void registerVehicle(Vehicle vehicle) {

        if (findVehicle(vehicle.getVehicleId()) == null) {
            vehicles.add(vehicle);
            System.out.println("Vehicle registered successfully.");
        } else {
            System.out.println("This vehicle ID already exists.");
        }
    }

    // Search for a vehicle
    public Vehicle findVehicle(String vehicleId) {

        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleId().equals(vehicleId)) {
                return vehicle;
            }
        }

        return null;
    }

    // Start servicing a vehicle
    public void startVehicleService(String vehicleId) {

        Vehicle vehicle = findVehicle(vehicleId);

        if (vehicle != null) {
            if (vehicle.isServiceCompleted()) {
                vehicle.startService();
                System.out.println("Service started successfully.");
            } else {
                System.out.println("This vehicle is already being serviced.");
            }
        } else {
            System.out.println("Vehicle not found.");
        }
    }

    // Add cost to a vehicle's service
    public void addCostToService(String vehicleId, double amount) {

        Vehicle vehicle = findVehicle(vehicleId);

        if (vehicle != null) {
            vehicle.addServiceCost(amount);
        } else {
            System.out.println("Vehicle not found.");
        }
    }

    // Complete vehicle servicing
    public void completeVehicleService(String vehicleId) {

        Vehicle vehicle = findVehicle(vehicleId);

        if (vehicle != null) {
            vehicle.completeService();
        } else {
            System.out.println("Vehicle not found.");
        }
    }

    // Display all registered vehicles
    public void displayAllVehicles() {

        System.out.println("\nALL REGISTERED VEHICLES");

        for (Vehicle vehicle : vehicles) {

            System.out.println("Vehicle ID: " + vehicle.getVehicleId());
            System.out.println("Registration Number: " + vehicle.getRegistrationNumber());
            System.out.println("Owner Name: " + vehicle.getOwnerName());
            System.out.println("Vehicle Type: " + vehicle.getVehicleType());
            System.out.println("Service Cost: GHC " + vehicle.getServiceCost());
            System.out.println("Service Completed: " + vehicle.isServiceCompleted());

            System.out.println("---------------------------");
        }
    }

    // Display vehicles awaiting service
    public void displayVehiclesAwaitingService() {

        System.out.println("\nVEHICLES AWAITING SERVICE");

        boolean found = false;

        for (Vehicle vehicle : vehicles) {

            if (!vehicle.isServiceCompleted()) {

                System.out.println("Vehicle ID: " + vehicle.getVehicleId());
                System.out.println("Owner Name: " + vehicle.getOwnerName());
                System.out.println("Registration Number: " + vehicle.getRegistrationNumber());
                System.out.println("Service Cost: GHC " + vehicle.getServiceCost());

                found = true;
                System.out.println("---------------------------");
            }
        }

        if (!found) {
            System.out.println("No vehicles are awaiting service.");
        }
    }

    // Calculate total service revenue
    public double calculateTotalServiceRevenue() {

        double totalRevenue = 0.0;

        for (Vehicle vehicle : vehicles) {
            totalRevenue += vehicle.getServiceCost();
        }

        return totalRevenue;
    }
}