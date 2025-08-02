package variable;

import org.testng.annotations.Test;

public class InstanceVariableWithConstructor2 {
	
	public static String india;
	public String usa;
	
	
	
	
	@Test 
	public void printGlobalStaticVariableValue() 
	{
		System.out.println(india);
		System.out.println(this.usa);
	
	}
	

}
