
package decorators;

import model.Car;

public class LeatherUpholstery extends AccessoryDecorator {

    public LeatherUpholstery(Car car) {
        super(car);
    }

    @Override
    public double getCost() {
        return car.getCost() + 3_500_000;
    }

    @Override
    public String getDescription() {
        return car.getDescription() + " + Leather Upholstery";
    }
}