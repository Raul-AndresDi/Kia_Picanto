
package decorators;

import model.Car;

public abstract class AccessoryDecorator implements Car {

    protected Car car;

    public AccessoryDecorator(Car car) {
        this.car = car;
    }

    @Override
    public double getCost() {
        return car.getCost();
    }

    @Override
    public String getDescription() {
        return car.getDescription();
    }
}