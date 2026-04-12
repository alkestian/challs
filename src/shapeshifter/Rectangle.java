package shapeshifter;

public class Rectangle implements IMyShape {

	private double height;
	
	private double width;

	public Rectangle(double height, double width) {
		this.height = height;
		this.width = width;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}
	
	@Override
	public double calculatePerimeter() {
		return (2 * this.height) + (2 * this.width);
	}

	@Override
	public double calculateArea() {
		return this.height * this.width;
	}

	@Override
	public String getShapeName() {
		return "Rectangle";
	}

}
