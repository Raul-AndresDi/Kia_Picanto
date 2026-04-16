
package decorators;

import model.Car;

public class RearCamera extends AccessoryDecorator {

    public RearCamera(Car car) {
        super(car);
    }

    @Override
    public double getCost() {
        return car.getCost() + 2_200_000;
    }

    @Override
    public String getDescription() {
        return car.getDescription() + " + 360 Rear Camera";
    }
}