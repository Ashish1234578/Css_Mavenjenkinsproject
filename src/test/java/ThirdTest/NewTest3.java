package ThirdTest;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest3 {
	@BeforeTest
	public void launch(){
		
	}
  @Test
  public void Truck() {
	  System.out.println("Hello 2");
  }
  @AfterTest
  public void close() {
	  
  }
}
