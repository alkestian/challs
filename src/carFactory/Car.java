package carFactory;

public class Car {
    private String make;
    private String model;
    private int horsePower;

    public Car() {}

    public Car(String make, String model, int horsePower) {
        this.make = make;
        this.model = model;
        this.setHP(horsePower);
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getHP() {
        return horsePower;
    }

    public void setHP(int horsePower) {
        if (horsePower > 0 && horsePower <= 1000) {
            this.horsePower = horsePower;
        } else {
            this.horsePower = -999;
        }
    }

    public void displayAll() {
        System.out.printf("Car\nMake: %s\nModel: %s\nHP: %d\n", this.make, this.model, this.horsePower);
    }
}
