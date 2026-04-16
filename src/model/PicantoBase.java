
package model;

public class PicantoBase implements Car {

    private String version;
    private double price;

    public PicantoBase(String version, double price) {
        this.version = version;
        this.price = price;
    }

    @Override
    public double getCost() {
        return price;
    }

    @Override
    public String getDescription() {
        return "Kia Picanto " + version;
    }
}
