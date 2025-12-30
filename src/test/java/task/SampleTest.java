package task;

import org.testng.annotations.Test;

public class SampleTest {
	@Test(groups="smoke")
	
	public void m1()
	{
		System.out.println("hi");
	}
	
	@Test
	public void m2()
	{
		System.out.println("hello");
	}
	

}
