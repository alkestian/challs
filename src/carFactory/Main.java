package carFactory;

public class Main {
    static void main() {
        Car car = new Car("Ford", "Fuckboi", 80);

        Car family = new FamilySaloon("Volvo", "Vulva", 10, true);

        RallyCar rally = new RallyCar();
        rally.setMake("Subaru");
        rally.setModel("Impreza");
        rally.setHP(120);
        rally.setArea(420.69);

        Car f1 = new F1("McLaren", "F1", 1000, 420.00);

        Car[] cars = {car, rally, family, f1};

        displayAllCars(cars);
        outputLowestHP(cars);
        outputDetailsOfMake(cars, "Subaru");
        outputAvgHP(cars);



    }

    public static void displayAllCars(Car[] cars) {
        for (Car c : cars) {
            c.displayAll();
            System.out.println();
        }
    }

    public static void outputLowestHP(Car[] cars) {
        int minHP = 1000000;
        String model = "";
        for (Car c : cars) {
            if (c.getHP() < minHP) {
                minHP = c.getHP();
                model = c.getModel();
            }
        }
        System.out.printf("Lowest HP car is model %s with %d HP\n", model, minHP);;
    }

    public static void outputDetailsOfMake(Car[] cars, String make) {
        for (Car c : cars) {
            if (c.getMake().equals(make)) {
                c.displayAll();
            }
        }
    }

    public static void outputAvgHP(Car[] cars) {
        int totalHP = 0;
        double avgHP;
        for (Car c : cars) {
            totalHP += c.getHP();
        }
        avgHP = (double) totalHP / cars.length;
        System.out.printf("%.2f\n", avgHP);
    }
}
