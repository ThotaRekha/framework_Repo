/**
 * 
 */
package pac1;

import org.testng.annotations.Test;

/**
 * 
 */
public class ContactTest {
 @Test
 public void createTest() {
	 System.out.println("createTest");
 }
 @Test
 public void modifyTest() {
	 System.out.println("modifyTest");
 }
 @Test
 public void modifyTestng() {
	 String browserValue = System.getProperty("browser");
     String urlValue = System.getProperty("url");
     String usernameValue = System.getProperty("userName");
     String passwordValue = System.getProperty("password");

     System.out.println(browserValue);
     System.out.println(urlValue);
     System.out.println(usernameValue);
     System.out.println(passwordValue);
     System.out.println("execute createContactTest");
 }
}
