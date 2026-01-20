package carFactory;

public class Main {
    static void main() {
        Car car = new Car("Ford", "Fuckboi", 80);
        car.displayAll();

        Car family = new FamilySaloon("Volvo", "Vulva", 10, true);
        family.displayAll();
    }
}
