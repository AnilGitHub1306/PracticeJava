package constructor;

public class ConstructorChaining2 extends ConstructorChaining1 {
	
	public ConstructorChaining2()
	{
		super(0);
		
		System.out.println("child class constructer");
	}
	
	public static void main(String[] args) {
		
		ConstructorChaining2 constobj2 = new ConstructorChaining2();
	}

}
