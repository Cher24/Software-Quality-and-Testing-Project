package sit707_week4_2;

/**
 * Main class to launch the Selenium test for Bunnings login page.
 * @author Cher
 */
public class Main 
{
    public static void main(String[] args)
    {
        SeleniumOperations.bunnings_login_page("https://www.bunnings.com.au/login");
    }
}
