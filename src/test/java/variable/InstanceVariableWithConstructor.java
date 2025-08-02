package variable;

import org.testng.annotations.Test;

public class InstanceVariableWithConstructor {
	
	public static String india;
	public String usa;
	
	
	public InstanceVariableWithConstructor()
	{
		india="Bharat";
		usa="power";
	}
	
	
	@Test 
	public void printGlobalStaticVariableValue() 
	{
		System.out.println(india);
		//System.out.println(this.usa);
	
	}
	

}
