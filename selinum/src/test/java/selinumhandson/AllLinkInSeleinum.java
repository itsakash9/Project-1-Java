package selinumhandson;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import java.util.List;

	public class AllLinkInSeleinum {
	    public static void main(String[] args) {
	        // Set path to chromedriver if not in system PATH
	        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
	        WebDriver driver = new ChromeDriver();
	        // Open the website
	        driver.get("https://www.example.com"); 
	        // Get all anchor tags
	        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
	        System.out.println("Total links found: " + allLinks.size());
	        // Print each link's text and URL
	        for (WebElement link : allLinks) {
	            String text = link.getText();
	            String href = link.getAttribute("href");
	            System.out.println("Text: " + text + " | URL: " + href);
	        }
	        // Close the browser
	        driver.quit();
	    }
	}

