package shapeshifter;

public class Square implements IMyShape {

	private double sideLength;
	
	public Square() {}
	
	public Square(double sideLength) {
		this.sideLength = sideLength;
	}

	public void setSideLength(double sideLength) {
		this.sideLength = sideLength;
	}

	public double getSideLength() {
		return this.sideLength;
	}

	@Override
	public String getShapeName() {
		return "Square";
	}

	@Override
	public double calculatePerimeter() {
		return this.sideLength * 4;
	}

	@Override
	public double calculateArea() {
		return this.sideLength * this.sideLength;
	}
	
}
