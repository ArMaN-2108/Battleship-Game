package battleships;

import battleships.ships.Aeroplane;
import battleships.ships.AircraftCarrier;
import battleships.ships.Battleship;
import battleships.ships.SimpleShip;

public class ShipDemo {

    public static void main(String[] args) {

        //Ship s = new SimpleShip("Battleship", "B",5);
        Ship s = new AircraftCarrier();

        System.out.println(s);
        s.rotate();
        System.out.println(s);
        s.rotate();
        System.out.println(s);
        s.rotate();
        System.out.println(s);
        s.rotate();
        System.out.println(s);

    }
}
