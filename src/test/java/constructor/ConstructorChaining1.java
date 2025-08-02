package constructor;

public class ConstructorChaining1 {
	
	public ConstructorChaining1()
	{
		System.out.println("parent class constructer - default");
	}
	
	public ConstructorChaining1(int a)
	{
		System.out.println("parent class constructer - 1 argument");
	}
	public ConstructorChaining1(int a, int b)
	{
		System.out.println("parent class constructer - 2 argument");
	}

}
