package variable;

import org.testng.annotations.Test;

public class InstanceStaticVariable {
	
	public static String india;
	public String usa;
	
	
	
	@Test
	public  void ValueAssignToTheGlobalVariable()
	{
		india = "Bharat";
		this.usa= "Power";
	}
	
	
	
	
	@Test (dependsOnMethods= {"ValueAssignToTheGlobalVariable"})
	public void printGlobalStaticVariableValue() 
	{
		System.out.println(india);
		System.out.println(this.usa);
	
	}
	

}
