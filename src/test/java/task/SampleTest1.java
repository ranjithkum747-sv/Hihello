package task;

import org.testng.annotations.Test;

public class SampleTest1 {
	@Test(groups="smoke")
	
	public void m1()
	{
		System.out.println("Ranjith");
	}
	
	@Test(groups="regresion")
	public void m2()
	{
		System.out.println("Kumar");
	}

}
