
package decorators;

import model.Car;

public class Sunroof extends AccessoryDecorator {

    public Sunroof(Car car) {
        super(car);
    }

    @Override
    public double getCost() {
        return car.getCost() + 4_200_000;
    }

    @Override
    public String getDescription() {
        return car.getDescription() + " + Panoramic Sunroof";
    }
}