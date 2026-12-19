class Student
{
	private int rollno;
	private String name;
	private static int examfee;

	public void setData(int rn,String na)
	{
		rollno=rn;
		name=na;
	}
	
	public static void setExamFee(int fee)
	{
		examfee=fee;
	}
	
	public static int getExamFee()
	{
		return examfee;
	}

	public void display()
	{
		System.out.println("Rollno is :"+ rollno);
		System.out.println("name is :"+ name);
		System.out.println("examfee is :"+ examfee);
		System.out.println("---------------------------");


	}
}
public class StaticDataMethod
{
	public static void main(String args[])
	{
		Student A=new Student();
		Student Q=new Student();
		A.setData(101,"Abc");
		Q.setData(102,"XYZ");
		A.setExamFee(1000);
		System.out.println("Data in A :");
		A.display();
		System.out.println("Data in Q is :");
		Q.display();
		Student.setExamFee(1500);
		System.out.println("exam fee is : "+ Student.getExamFee());
		System.out.println("data in A is :");
		A.display();





	}
}