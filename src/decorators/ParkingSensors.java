
package decorators;

import model.Car;

public class ParkingSensors extends AccessoryDecorator {

    public ParkingSensors(Car car) {
        super(car);
    }

    @Override
    public double getCost() {
        return car.getCost() + 1_500_000;
    }

    @Override
    public String getDescription() {
        return car.getDescription() + " + Parking Sensors";
    }
}
