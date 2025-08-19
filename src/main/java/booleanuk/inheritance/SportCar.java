package booleanuk.inheritance;

public class SportCar extends Car {

    public SportCar(int topSpeed, String transmissionType) {

        super(topSpeed, transmissionType);
    }

    @Override
    public void changeColor(String color) {
        super.changeColor(color);
    }
}
