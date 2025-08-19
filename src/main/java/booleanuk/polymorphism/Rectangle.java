package booleanuk.polymorphism;

public class Rectangle implements Shape, Colored {

    private int sideX;
    private int sideY;

    private String color;

    public Rectangle(int sideX, int sideY, String color) {

        setSideX(sideX);
        setSideY(sideY);
        setColor(color);
    }

    public int getSideX() {

        return sideX;
    }
    public void setSideX(int sideX) {

        this.sideX = sideX;
    }

    public int getSideY() {

        return sideY;
    }
    public void setSideY(int sideY) {

        this.sideY = sideY;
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
        return 2 * sideX + 2 * sideY;
    }

    @Override
    public int getArea() {
        return sideX * sideY;
    }
}
