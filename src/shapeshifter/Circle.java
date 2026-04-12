package shapeshifter;

public class Circle implements IMyShape {

	double radius;

	double circumference;

	double diameter;

	public Circle() {
	}

	public Circle(double radius) {
		this.radius = radius;
		this.diameter = radius * 2;
		setCircumference(radius);
	}

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
		this.diameter = radius * 2;
	}

	public double getCircumference() {
		return circumference;
	}

	public void setCircumference(double circumference) {
		if (this.radius > 0) {
			this.circumference = calculatePerimeter();
		}
	}

	public double getDiameter() {
		return diameter;
	}

	@Override
	public String getShapeName() {
		return "Circle";
	}

	@Override
	public double calculatePerimeter() {
		return 2 * Math.PI * this.radius;
	}

	@Override
	public double calculateArea() {
		return Math.PI * (this.radius * this.radius);
	}
}
