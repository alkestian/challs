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
        System.out.println("Family Saloon");
        super.displayAll();
        System.out.printf("Metallic: %s\n", this.metallicPaint);
    }
}
