package Shape;

interface Shape {
	void draw();
	double calculateArea();
}
class Circle implements Shape {
	private double radius;
	
	public Circle(double radius) {
		this.radius = radius;
	}
	
	@Override
	public void draw() {
		System.out.printf("반지름이 %.2f인 원을 그립니다\n",radius);
	}
	@Override
	public double calculateArea() {
		return 3.14 * radius * radius;
	}
}
class Triangle implements Shape {
	private double height;
	private double line;
	
	public Triangle(double height,double line) {
		this.height = height;
		this.line = line;
	}
	
	@Override
	public void draw() {
		System.out.printf("밑변 %.2f,높이 %2.f인 삼각형을 그립니다\n",line,height);
	}
	@Override
	public double calculateArea() {
		return (height * line)/2;
	}
}

class Rectangle implements Shape {
	private double width ;
	private double length;
	
	public Rectangle(double width,double length) {
		this.width = width;
		this.length = length;
	}
	
	@Override
	public void draw() {
		System.out.printf("가로 %.2f,세로 %2.f인 사각형을 그립니다\n",width,length);
	}
	@Override
	public double calculateArea() {
		return (width * length);
	}
}

public class Polygon {
	static void drawShape(Shape shape) {
		shape.draw();
		System.out.println("면적:" + shape.calculateArea());
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle circle = new Circle(5.0);
		drawShape(circle);
		Triangle triangle = new Triangle(6,6);
		drawShape(triangle);
		Rectangle rectangle = new Rectangle(5,11);
		drawShape(rectangle);
		
	}

}
