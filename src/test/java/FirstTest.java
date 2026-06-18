import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTest {

    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();

        driver.get("https://google.com");

        System.out.println("Page Title is: " + driver.getTitle());
    }



}
