package FirstTest;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest1 {
	@BeforeTest
	public void launch(){
		
	}
  @Test
  public void f() {
	  System.out.println("Hello");
  }
  @AfterTest
  public void close() {
	  
  }
}
