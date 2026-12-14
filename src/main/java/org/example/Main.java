package org.example;

import org.example.parkinglot.HourlyPricing;
import org.example.parkinglot.ParkingLot;
import org.example.parkinglot.model.*;
import org.example.tictactoe.*;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//      *********************** parking lot testcases ***************************************

//        Floor f1 = new Floor(1, List.of(
//                new ParkingSpot("F1-S1", VehicleType.BIKE),
//                new ParkingSpot("F1-S2", VehicleType.CAR),
//                new ParkingSpot("F1-S3", VehicleType.TRUCK)));
//        Floor f2 = new Floor(2, List.of(
//                new ParkingSpot("F2-S1", VehicleType.CAR),
//                new ParkingSpot("F2-S2", VehicleType.CAR)));
//
//        ParkingLot lot = new ParkingLot(List.of(f1, f2), new HourlyPricing());
//
//        Ticket t1 = lot.park(new Vehicle("KA01AB1234", VehicleType.CAR));
//        System.out.println("Car 1 parked at " + t1.getSpot().getId());
//        Ticket t2 = lot.park(new Vehicle("KA02CD5678", VehicleType.CAR));
//        System.out.println("Car 2 parked at " + t2.getSpot().getId());
//        System.out.println("Car 1 pays: " + lot.exit(t1.getId()));

        /* ******************************************* tic-tac-toi *****************************/


        Board board = new Board(3);
        Scanner s = new Scanner(System.in);
        List<IPlayer> playerList = List.of(new HumanPlayer("Jeevan", Symbol.O,s), new ComputerPlayer(Symbol.X));

        Game game = new Game(board, playerList);

        game.play();

        if(game.getStatus() == GameStatus.WON) System.out.println("Game Status : " + game.getStatus() + "\nPlayer : " + game.getWinner().getName() + " " + game.getWinner().getSymbol());
        else System.out.println("Game Status : " + game.getStatus());
    }
}