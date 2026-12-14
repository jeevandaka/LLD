package org.example.parkinglot.model;

public class ParkingSpot {
    private String id;
    private VehicleType vehicleType;
    private Vehicle parkedVehicle;

    public ParkingSpot(String id, VehicleType vehicleType) {
        this.id = id;
        this.vehicleType = vehicleType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public void setParkedVehicle(Vehicle parkedVehicle) {
        this.parkedVehicle = parkedVehicle;
    }

    public boolean isFree(){
        return parkedVehicle == null;
    }

    public boolean canFit(Vehicle vehicle){
        return isFree() && vehicle.getVehicleType() == vehicleType;
    }

    public Vehicle park(Vehicle vehicle){
        this.parkedVehicle = vehicle;
        return parkedVehicle;
    }

    public void free(){
        this.parkedVehicle = null;
    }

}
