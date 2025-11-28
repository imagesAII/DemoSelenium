package Actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestSlider {

	public static void main(String[] args) {

		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		
		driver.manage().window().maximize();
		
		WebElement min_slider = driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
		
		System.out.println("Location of the slider at first : "+min_slider.getLocation()); // (59, 252) = (x, y )
		
		Actions act = new Actions(driver);
		
		act.dragAndDropBy(min_slider, 100, 252).perform(); // y remains same as we have x axis
//		
		System.out.println("Location of the slider at second : "+min_slider.getLocation()); // (160, 250)
		
		WebElement max_slider = driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
		
		//id attribute is not available for this element
		
		System.out.println("The max position of the slider before "+max_slider.getLocation());//(517, 252)
		
		
		act.dragAndDropBy(max_slider, -100, 252).perform();
		
		System.out.println("Location of the slider at the max position after is "+max_slider.getLocation());// (416, 252)
		
	}

}
