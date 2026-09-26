package domain;

import java.util.UUID;

public class Vehicle {
    private UUID id;
    private String licensePlate;
    private VehicleType vehicleType;

    public static enum VehicleType {
        BIKE, CAR, TRUCK, EV
    }

    public Vehicle(String licensePlate, VehicleType vehicleType) {
        this.id = UUID.randomUUID();
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }

    // Getters and Setters

    public String getLicensePlate() {
        return this.licensePlate;
    }

    public UUID getId() {
        return this.id;
    }

    public VehicleType getVehicleType() {
        return this.vehicleType;
    }

    @Override
    public String toString() {
        return "Vehicle{" + "id=" + id + ", licensePlate=" + licensePlate +
                ", vehicleType=" + vehicleType + "}";
    }

}