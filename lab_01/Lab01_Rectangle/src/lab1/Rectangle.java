package lab1;

public class Rectangle {
	int x,y;
	Rectangle(){
		x=1;
		y=1;
	}
	Rectangle(int a,int b){
		x=a;
		y=b;
	}
	double findArea() {
		return x*y;
	}
	double findPerimeter() {
		return (x+y)*2;
	}
	double findDiagonal() {
		return Math.sqrt(x*x+y*y);
	}
	boolean isSquare() {
		return x==y;
	}
}