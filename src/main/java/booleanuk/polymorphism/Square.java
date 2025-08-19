package booleanuk.polymorphism;

public class Square implements Shape, Colored {

    private int side;
    private String color;

    public Square(int side, String color) {

        setSide(side);
        setColor(color);
    }

    public int getSide() {

        return side;
    }
    public void setSide(int side) {

        this.side = side;
    }

    @Override
    public String getColor() {
        return color;
    }

    public void setColor(String color) {

        this.color = color;
    }

    @Override
    public int getPerimeter() {
        return 4 * side;
    }

    @Override
    public int getArea() {
        return side * side;
    }

    @Override
    public String toString() {

        return "Square:\n" +
                "\n\tside: " + getSide() +
                "\n\tcolor: " + getColor() +
                "\n" +
                "\n\tperimeter: " + getPerimeter() +
                "\n\tarea: " + getArea();
    }
}
