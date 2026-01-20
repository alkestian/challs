package blackFriday;

public class MobilePhone {
    private String make;
    private String model;
    private int rating;

    public MobilePhone() {}

    public MobilePhone(String make, String model, int rating) {
        this.make = make;
        this.model = model;
        this.rating = rating;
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

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
        } else {
            System.out.println("Invalid rating value. Must be whole number between 1 and 5.");
        }
    }

    @Override
    public String toString() {
        return make + " " + model + " is rated " + rating + "/5";
    }
}
