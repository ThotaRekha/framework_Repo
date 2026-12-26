/**
 * 
 */
package pac1;

import org.testng.annotations.Test;

/**
 * here we are checking how to pass the parameters during runtime
 * @author Rekha
 * 
 */
public class CommandLineParameterTest {
	/**
	 * @param browser
	 * @param url
	 * @param userName
	 * @param password
     */
    @Test
    public void createContactTest() {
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
    
    @Test
    public void modifyContactTest() {
    	System.out.println("execute modifyContactTest");
    
    }
    @Test
    public void modifyTest() {
    	System.out.println("execute modifyContactTest");
    
    }
}