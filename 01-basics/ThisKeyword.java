class Country
{
	private String name;
	private String capital;
	
	public Country(String name,String capital)
	{
		this.name=name;
		this.capital=capital;
	}
	
	public void display()
	{
		System.out.println("name is :"+name);
		System.out.println("capital is :"+ capital);
		System.out.println("------------------------");


	}
}
public class ThisKeyword
{
	public static void main(String args[])
	{
		Country Q=new Country("Germany","berlin");
		Q.display();
		Q=new Country("Belgium","brussels");
		Q.display();
	}
}