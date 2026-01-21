package carFactory;

public class F1 extends Car {
    private double area;

    public F1() {}

    public F1(String make, String model, int horsePower, double area) {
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
        System.out.println("F1 Car");
        super.displayAll();
        System.out.printf("Area: %.2f\n", this.area);

    }
}
