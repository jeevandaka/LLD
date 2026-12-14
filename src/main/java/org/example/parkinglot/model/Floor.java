package org.example.parkinglot.model;

import java.util.List;

public class Floor {
    private int number;
    private List<ParkingSpot> spots;

    public Floor(int number, List<ParkingSpot> spots) {
        this.number = number;
        this.spots = spots;
    }

    public ParkingSpot getSpot(Vehicle v){
        for(ParkingSpot s : spots){
            if(s.canFit(v)){
                return s;
            }
        }
        return null;
    }

    public int getNumber() {
        return number;
    }
}
