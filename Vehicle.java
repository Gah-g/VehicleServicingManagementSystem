public class Vehicle {

    private String vehicleId;
    private String registrationNumber;
    private String ownerName;
    private String vehicleType;
    private double serviceCost;
    private boolean serviceCompleted;

    // Constructor
    public Vehicle(String vehicleId, String registrationNumber,
                   String ownerName, String vehicleType) {

        this.vehicleId = vehicleId;
        this.registrationNumber = registrationNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.serviceCost = 0.0;
        this.serviceCompleted = true;
    }

    // Getters
    public String getVehicleId() {
        return vehicleId;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getServiceCost() {
        return serviceCost;
    }

    public boolean isServiceCompleted() {
        return serviceCompleted;
    }

    // Setters
    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    // Commence service
    public void startService() {
        serviceCost = 0.0;
        serviceCompleted = false;
    }

    // Add service cost
    public void addServiceCost(double amount) {
        if (amount > 0 && !serviceCompleted) {
            serviceCost += amount;
        } else {
            System.out.println("Invalid amount or vehicle is not awaiting service.");
        }
    }

    // Finalize service
    public void completeService() {
        if (!serviceCompleted) {
            serviceCompleted = true;
            System.out.println("Service completed successfully.");
        } else {
            System.out.println("No active service to complete.");
        }
    }
}
