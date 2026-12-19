import javax.swing.*;
class Person
{
	private String name;
	
	public void accept()
	{
	name=JOptionPane.showInputDialog("Enter a name");
	}
	
	public void display()
	{
	System.out.println("name is :"+ name);

	}
}
class Employee extends Person
{
	private int empid;
	
	public void accept()
	{
	empid=Integer.parseInt(JOptionPane.showInputDialog("Enter a employee id"));
	super.accept();
	}
	
	public void display()
	{
	System.out.println("employee id is :"+ empid);
	super.display();
	}

}
public class SingleInheritance
{
	public static void main(String args[])
	{
		Employee Q;
		Q=new Employee();
		Q.accept();
		System.out.println("employee detail is :");
		Q.display();		
	
	}
}