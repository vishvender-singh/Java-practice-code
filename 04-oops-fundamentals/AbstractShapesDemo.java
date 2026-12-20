abstract class Shapes
{
	abstract public void draw();

	public void fill()
	{
		System.out.println("filled callled");
	}
}
class Line extends Shapes
{
	public void draw()
	{
		System.out.println("Draw of line called");
	}
}
class Rectangle extends Shapes
{
	public void draw()
	{
		System.out.println("Draw of Recatngle called");
	}
}

	
public class AbstractShapesDemo
{
	public static void main(String args[])
	{
		Line A=new Line();
		A.draw();
		Rectangle Q=new Rectangle();
		Q.draw();
		Q.fill();
		Shapes R=new Line();
		R.fill();
		R=new Rectangle();
		R.draw();
	}
}