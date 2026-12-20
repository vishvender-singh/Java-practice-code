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
class Manager extends Employee
{
	private String dept;
	
	public void accept()
	{
	super.accept();
	dept=JOptionPane.showInputDialog("Enter Department name");
	}
	
	public void display()
	{
	super.display();
	System.out.println("Department is :"+ dept);

	}

       
  	
}

public class MultilevelInheritance
{
	public static void main(String args[])
	{
		Manager Q;
		Q=new Manager();
		Q.accept();
		System.out.println("employee detail is :");
		Q.display();		
	
	}
}