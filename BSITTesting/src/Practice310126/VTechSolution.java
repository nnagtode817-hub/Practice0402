package Practice310126;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class VTechSolution {

	WebDriver driver;
	
	public static void main(String[] args) {
	
		VTechSolution v1 = new VTechSolution();
		v1.L1();

	}
    public void L1()
    {
    driver = new ChromeDriver();
    driver.get("https://vinothqaacademy.com/demo-site/");
    
   
    // Registration  page
    driver.findElement(By.xpath("//*[contains(@name,'vfb-5')]")).sendKeys("Nandini");
    driver.findElement(By.xpath("//*[contains(@name,'vfb-7')]")).sendKeys("Giri");
    
    
    //gender....radio button
    
    List<WebElement> gn = driver.findElements(By.xpath("//*[contains(@type,'radio')]/following-sibling::*"));
	System.out.println("size of gender:" + gn.size());
	for(WebElement gender : gn) {
		if(gender.getText().equalsIgnoreCase("Female")) {
			gender.click();
			break;
		}
		
	}
	
	// for deselecting check box	
	
	WebElement checkbox = driver.findElement(By.cssSelector("#vfb-20-3"));
	
	if (checkbox.isSelected()) {
		 checkbox.click();
	} else {
	    
	    System.out.println("Checkbox is already deselected.");
	}
	
	// check box	
	
			String[] check = {"Selenium WebDriver", "Java", "TestNG","DevOps","Functional Testing","Others"};
			for (int i = 0; i < check.length; i++)
			{
				
			String xpath = "//*[contains(text(),'"+check[2]+"')]/parent::*";
			
			 driver.findElement(By.xpath(xpath)).click();
				
			}
	
		// address
			
	driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/div/section/div/div/div/div/div/div/div/form/fieldset/ul/li[5]/div/span[2]/input")).sendKeys("Yavatmal,MH");		
	
	//street address
	
	driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/div/div/section/div/div/div/div/div/div/div/form/fieldset/ul/li[5]/div/span[3]/input")).sendKeys("wadgaon");		

	
	
	
	}
	}
    
    
    


