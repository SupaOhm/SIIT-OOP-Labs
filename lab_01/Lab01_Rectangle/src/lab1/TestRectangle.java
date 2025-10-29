package lab1;

public class TestRectangle {
	public static void main(String[] args) {
		Rectangle box1 = new Rectangle();
		System.out.println("Area: "+box1.findArea());
		System.out.println("Perimeter: "+box1.findPerimeter());
		System.out.println("Diagonal: "+box1.findDiagonal());
		if (box1.isSquare()) {
			  System.out.println("It is a square box.");
			} 
		else {
			  System.out.println("It is not a square");
			}
		Rectangle box2 = new Rectangle(5,6);
		System.out.println("Area: "+box2.findArea());
		System.out.println("Perimeter: "+box2.findPerimeter());
		System.out.println("Diagonal: "+box2.findDiagonal());
		if (box2.isSquare()) {
			  System.out.println("It is a square box.");
			} 
		else {
			  System.out.println("It is not a square");
			}
	}
}
