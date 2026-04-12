package shapeshifter;

import java.util.Random;

public class Main {

	public static void main(String[] args) {
		IMyShape myShape[] = new IMyShape[10];

		Random gen = new Random();

		int temp = 0;

		for (int loop = 0; loop < 10; loop++) {
			temp = gen.nextInt(3);
			switch (temp) {
			case 0:
				myShape[loop] = new Circle(gen.nextDouble() * gen.nextInt(10));
			case 1:
				myShape[loop] = new Square(gen.nextDouble() * gen.nextInt(10));
			case 2:
				myShape[loop] = new Rectangle(gen.nextDouble() * gen.nextInt(10), gen.nextDouble() * gen.nextInt(10));
			}
		}
		
		displayShapes(myShape);
	}
	
	public static void displayShapes(IMyShape[] myShape) {
		for (IMyShape shape : myShape) {
			System.out.println(shape.getShapeName());
			System.out.printf("area: %.2f\n", shape.calculateArea());
			System.out.printf("perimeter: %.2f\n", shape.calculatePerimeter());
			
			if (shape instanceof Square) {
				Square sq = (Square)shape;
				System.out.println("side length: " + sq.getSideLength());
			} else if (shape instanceof Circle) {
				Circle cir = (Circle)shape;
				System.out.println("radius: " + cir.getRadius());
			} else {
				Rectangle rect = (Rectangle)shape;
				System.out.printf("height: %.2f\nwidth: %.2f\n", rect.getHeight(), rect.getWidth());
			}
		}
	
	}
	
}

