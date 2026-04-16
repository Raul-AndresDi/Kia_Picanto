
package decorators;

import model.Car;

public class Rims extends AccessoryDecorator {

    public Rims(Car car) {
        super(car);
    }

    @Override
    public double getCost() {
        return car.getCost() + 2_800_000;
    }

    @Override
    public String getDescription() {
        return car.getDescription() + " + 15\" Alloy Rims";
    }
}