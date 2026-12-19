class Person
{
	private String name;
	
	public Person()
	{
		name="undefined";
	}
	public Person(String na)
	{
		name=na;
	}
	public void display()
	{
		System.out.println("name is :"+name);
	}
}
class Employee extends Person
{
	private int empid,salary;
	
	public Employee()
	{
		empid=0;
		salary=0;
	}
	public Employee(int eid,String na,int sal)
	{
		super(na);
		empid=eid;
		salary=sal;
	}
	public void display()
	{
		System.out.println("Employee id is :"+empid);
		super.display();
		System.out.println("salary is :"+salary);
	}
}
class Manager extends Employee
{
	private String department;
	public Manager(int eid,String na,int sal,String dep)
	{
		super(eid,na,sal);
		department=dep;
	}	
	public Manager()
	{
		department="undefined";
	}
	public void display()
	{
		super.display();
		System.out.println("department is :"+department);
	}
}
public class JavaConstructorChaining
{
	 public static void main(String args[])
	{
		Manager A=new Manager(100,"ABC",20000,"Sales");
		A.display();
	}
}