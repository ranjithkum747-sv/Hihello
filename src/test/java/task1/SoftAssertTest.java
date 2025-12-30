package task1;


import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest {
	@Test
	public void m1() {

		SoftAssert sa = new SoftAssert();
		System.out.println("-----step1----");
		System.out.println("-----step2----");
		
		sa.assertEquals("A", "A");
		System.out.println("---step3 ---");
		System.out.println("---step4 ---");
		sa.assertAll();
		
		
		
		
	}
	@Test
	public void m2() {
		int a= 5;
		
		     SoftAssert sa = new SoftAssert();
		
		System.out.println("-----step1----");
		System.out.println("-----step2----");
		
		sa.assertNull(a);
		sa.assertAll();
		System.out.println("-----step3----");
		System.out.println("-----step4----");
		
	}

	

}
