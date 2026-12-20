public class StringConstructors
{
	public static void main(String args[])
	{
		String A=new String(); //Costructor 1
		String D=new String("Clock"); //Costructor 2
		System.out.println("A is :"+ A); 
		System.out.println("D is :"+ D);
		char E[]={'s','u','n','c','i','t'};
		String F=new String(E);   //Costructor 3
		System.out.println("F is :"+ F);
		String J=new String(E,0,3); 	//Costructor 4
		System.out.println("J is :"+ J);
		byte M[]={97,98,99,100};
		String N=new String(M);   		//Costructor 5
		System.out.println("N is :"+ N);
		String P=new String(M,0,3);		//Costructor 6
		System.out.println("P is :"+ P);
	
	
		
	}
}