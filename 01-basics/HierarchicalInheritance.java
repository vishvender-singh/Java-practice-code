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
class Student extends Person
{
	private int rollno;
	
	public void accept()
	{
	rollno=Integer.parseInt(JOptionPane.showInputDialog("Enter rollno"));
	super.accept();
	}
	
	public void display()
	{
	System.out.println("rollno is :"+ rollno);
	super.display();
	}

}
public class HierarchicalInheritance
{
	public static void main(String args[])
	{
		Employee Q;
		Q=new Employee();
		Q.accept();
		System.out.println("employee detail is :");
		Q.display();
		Student R;
		R=new Student();
		R.accept();
		System.out.println("student detail is :");
		R.display();		
			
				
	
	}
}