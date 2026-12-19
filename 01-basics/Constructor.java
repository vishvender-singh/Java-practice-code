class Country
{
	private String name;
	private String capital;
	
	public Country()
	{
		name="India";
		capital="new delhi";
	}
	public Country(String na,String ca)
	{
		name=na;
		capital=ca;
	}
	
	public Country(String na)
	{
		name=na;
		capital="undefined";
	}

	public void setCapital(String ca)
	{
		capital=ca;
	}

	public void display()
	{
		System.out.println("Country name is :"+ name);
		System.out.println("Capital is :"+ capital);
		System.out.println("----------------------------");

	}
}
public class Constructor
{
	public static void main(String args[])
	{
		Country A=new Country();
		System.out.println(" data in A is :");
		A.display();
		Country B=new Country("Barbados","bridgetown");
		System.out.println("data in B is :");
		B.display();
                Country C=new Country("Saint Lucia");
		C.setCapital("Castria");
		System.out.println("Data in c is");
		C.display();



	}
}