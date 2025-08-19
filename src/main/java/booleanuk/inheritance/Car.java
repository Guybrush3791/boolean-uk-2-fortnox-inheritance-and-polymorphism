package booleanuk.inheritance;

public class Car extends Vehicle {

    String transmissionType;

    @Override
    public void changeColor(String color) {

        System.out.println("change color");
    }

    public Car(int topSpeed, String transmissionType) {
        super(topSpeed);

        setTransmissionType(transmissionType);
    }

    public String getTransmissionType() {

        return transmissionType;
    }
    public void setTransmissionType(String transmissionType) {

        this.transmissionType = transmissionType;
    }

    @Override
    public String move() {

        String vMove = super.move();

        return "Super-Speed " + vMove;
    }

    @Override
    public String toString() {

        return super.toString() + "\n"
                + "transmission type: " + getTransmissionType();
    }
}
