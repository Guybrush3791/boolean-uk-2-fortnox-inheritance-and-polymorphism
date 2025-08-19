package booleanuk.inheritance;

public abstract class Vehicle {

    private int topSpeed;
    private String color;

    public abstract void changeColor(String color);

//    public Vehicle() {}
    public Vehicle(int topSpeed) {

        setTopSpeed(topSpeed);
    }
    public Vehicle(String color) {

        setColor(color);
    }
    public Vehicle(int topSpeed, String color) {

        setTopSpeed(topSpeed);
        setColor(color);
    }

    public int getTopSpeed() {

        return topSpeed;
    }
    public void setTopSpeed(int topSpeed) {

        this.topSpeed = topSpeed;
    }

    public String getColor() {

        return color;
    }
    public void setColor(String color) {

        this.color = color;
    }

    public String move() {

        return "Moving at " + getTopSpeed();
    }

    @Override
    public String toString() {

        return "top speed: " + getTopSpeed() + "\n"
                + "color: " + getColor()
                ;
    }
}
