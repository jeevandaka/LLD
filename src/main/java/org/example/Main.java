package org.example;

import org.example.librarymanagment.FinePerDay;
import org.example.librarymanagment.LibraryManager;
import org.example.librarymanagment.model.*;
import org.example.tictactoe.*;

import java.time.LocalDateTime;
import java.util.HashMap;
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


//        Board board = new Board(3);
//        Scanner s = new Scanner(System.in);
//        List<IPlayer> playerList = List.of(new HumanPlayer("Jeevan", Symbol.O,s), new ComputerPlayer(Symbol.X));
//
//        Game game = new Game(board, playerList);
//
//        game.play();
//
//        if(game.getStatus() == GameStatus.WON) System.out.println("Game Status : " + game.getStatus() + "\nPlayer : " + game.getWinner().getName() + " " + game.getWinner().symbol());
//        else System.out.println("Game Status : " + game.getStatus());

        /* ******************************************* library management *****************************/

        Book b1 = new Book("Clean Code","Clean","Clean");
        Book b2 = new Book("Jeevan","Jeevan","Life");
        Book b3 = new Book("Computer","Jeevan", "Computer");

        LibraryManager libraryManager = new LibraryManager();
        libraryManager.addBook(b1);
        libraryManager.addBookCopy(b1,new BookCopy(1,b1, BookCopyStatus.AVAILABLE));
        libraryManager.addBookCopy(b1,new BookCopy(2,b1, BookCopyStatus.AVAILABLE));
        libraryManager.addBookCopy(b1,new BookCopy(3,b1, BookCopyStatus.AVAILABLE));
        libraryManager.addBook(b2);
        libraryManager.addBookCopy(b2,new BookCopy(1,b2, BookCopyStatus.AVAILABLE));
        libraryManager.addBookCopy(b2,new BookCopy(2,b2, BookCopyStatus.AVAILABLE));
        libraryManager.addBookCopy(b2,new BookCopy(3,b2, BookCopyStatus.AVAILABLE));
        libraryManager.addBook(b3);
        libraryManager.addBookCopy(b3,new BookCopy(1,b3, BookCopyStatus.AVAILABLE));
        libraryManager.addBookCopy(b3,new BookCopy(2,b3, BookCopyStatus.AVAILABLE));

        Member m1 = new Member(1,"jeevan",5);
        Member m2 = new Member(2,"priya",3);

        Receipt r1 = libraryManager.borrowBook(m1,b1, LocalDateTime.of(2026, 12, 1, 14, 30));
        Receipt r2 = libraryManager.borrowBook(m1,b1, LocalDateTime.now());
        Receipt r3 = libraryManager.borrowBook(m1,b1,LocalDateTime.now());
        Receipt r4 = libraryManager.borrowBook(m1,b1,LocalDateTime.now());
        libraryManager.returnBook(r1.getBookCopy(), LocalDateTime.now(),new FinePerDay());

        Receipt r5 = libraryManager.borrowBook(m2,b3,LocalDateTime.now());
        Receipt r6 = libraryManager.borrowBook(m1,b3,LocalDateTime.now());

        Receipt r7 = libraryManager.borrowBook(m2,b3,LocalDateTime.now());
        Receipt r8 = libraryManager.borrowBook(m1,b1,LocalDateTime.now());

        System.out.println("No of books can m1 borrow " + m1.noOfBooksCanBorrow());
        System.out.println("No of books can m2 borrow " + m2.noOfBooksCanBorrow());

    }
}