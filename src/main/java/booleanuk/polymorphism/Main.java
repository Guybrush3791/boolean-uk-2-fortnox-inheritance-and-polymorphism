package booleanuk.polymorphism;

import java.util.ArrayList;
import java.util.List;

public class Main {


    public static void main(String[] args) {

        List<String> strList = new ArrayList<>();

        List<Square> squares = List.of(
                new Square(10, "blue"),
                new Square(120, "green"),
                new Square(1, "purple"),
                new Square(5, "yellow"),
                new Square(17, "black")
            );

        List<Rectangle> rectangles = List.of(
                new Rectangle(10, 12, "blue"),
                new Rectangle(120, 19, "green"),
                new Rectangle(1, 1, "purple"),
                new Rectangle(5, 101, "yellow"),
                new Rectangle(17, 5, "black")
        );

        List<Shape> shapes = List.of(
                new Square(10, "blue"),
                new Square(120, "green"),
                new Square(1, "purple"),
                new Square(5, "yellow"),
                new Square(17, "black"),
                new Rectangle(10, 12, "blue"),
                new Rectangle(120, 19, "green"),
                new Rectangle(1, 1, "purple"),
                new Rectangle(5, 101, "yellow"),
                new Rectangle(17, 5, "black")
        );

        int sumArea = 0;
        for (Shape s : shapes)
            sumArea += s.getArea(); // for `Shape` instances
//            System.out.println(s.getColor()); // for `Color` instances

        // without polymorphism
//        for (Square s : squares)
//            sumArea += s.getArea();
//        for (Rectangle r : rectangles)
//            sumArea += r.getArea();
    }
}
