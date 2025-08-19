package booleanuk.inheritance;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Vehicle v = new Car(150, "manual");
        Car c = new Car(150, "manual");

        System.out.println(v);
        System.out.println("--------------------\n");
        System.out.println(c);
        System.out.println("--------------------\n");

        String vMove = v.move();
        String cMove = c.move();

        System.out.println("vehicle move: "+ vMove);
        System.out.println("--------------------\n");
        System.out.println("car move: "+ cMove);
        System.out.println("--------------------\n");

        SportCar sp = new SportCar(250, "manual");
        System.out.println(sp);
        System.out.println("--------------------\n");

        sp.changeColor("blue");

        List<String> ml1 = new ArrayList<>();
        List<String> ml2 = new LinkedList<>();

        ml1.add("str");
        ml2.add("str");
    }
}
