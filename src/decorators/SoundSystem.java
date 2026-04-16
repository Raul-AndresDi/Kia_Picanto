
package decorators;

import model.Car;

public class SoundSystem extends AccessoryDecorator {

    public SoundSystem(Car car) {
        super(car);
    }

    @Override
    public double getCost() {
        return car.getCost() + 1_900_000;
    }

    @Override
    public String getDescription() {
        return car.getDescription() + " + 8-Speaker Sound System";
    }
}