package carFactory;

public class RallyCar extends Car {
    private double area;

    public RallyCar() {}

    public RallyCar(String make, String model, int horsePower, double area) {
        super(make, model, horsePower);
        this.area = area;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    @Override
    public void displayAll() {
        System.out.println("Rally Car");
        super.displayAll();
        System.out.printf("Area: %.2f\n", this.area);
    }
}
