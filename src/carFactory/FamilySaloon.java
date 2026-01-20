package carFactory;

public class FamilySaloon extends Car {
    private boolean metallicPaint;

    public FamilySaloon() {}

    public FamilySaloon(String make, String model, int horsePower, boolean metallicPaint) {
        super(make, model, horsePower);
        this.metallicPaint = metallicPaint;
    }

    public boolean getMetallicPaint() {
        return metallicPaint;
    }

    public void setMetallicPaint(boolean metallicPaint) {
        this.metallicPaint = metallicPaint;
    }

    @Override
    public void displayAll() {
        System.out.printf("Family Saloon\nMake: %s\nModel: %s\nHP: %d\nMetallic: %s", this.getMake(), this.getModel(), this.getHP(), this.metallicPaint);
    }
}
