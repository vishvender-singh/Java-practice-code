interface First
{
	double PI=3.14;
	int ARRSIZE=10;
	public void show();
}
class My implements First
{
	public void show()
	{
		System.out.println("PI is"+ PI);
		System.out.println("Array size is "+ARRSIZE);
		//PI=3.5 error because PI is constant
	}
}
public class Interface
{
	public static void main(String args[])
	{
		My A=new My();
		A.show();
		First N;
		N=new My();
		N.show();
	}
}
