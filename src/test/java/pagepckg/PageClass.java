package pagepckg;

import static org.testng.Assert.assertTrue;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.logging.FileHandler;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;

public class PageClass {
	WebDriver driver;
	
	@FindBy(xpath="//a[contains(text(),'Login')]")
	WebElement dclogin;
	
	@FindBy(name="email")
	WebElement dcemail;
	
	@FindBy(name="password")
	WebElement dcpassword;
	
	@FindBy(xpath="//*[@id=\"Loginform\"]/div[2]/div[3]/div[1]/input")
	WebElement logbtn;
	
	@FindBy(xpath="/html/body/div[2]/div[1]/div[2]/div/div/div[2]/div/div[2]/div/button")
	WebElement welcomemenu;
	
	@FindBy(xpath="/html/body/div[2]/div[1]/div[2]/div/div/div[2]/div/div[2]/div/ul/li[1]/a")
	WebElement myprofile;
	
	@FindBy(xpath="//*[@id=\"postaladdress\"]")
	WebElement dcaddres;
	
	@FindBy(xpath="//*[@id=\"city\"]")
	WebElement dccity;
	
	@FindBy(name="pincode")
	WebElement dcpin;
	
	@FindBy(name="dob")
	WebElement dcdob;
	
	@FindBy(xpath="//*[@id=\"profileUpdate\"]/div[5]/div/input")
	WebElement dcsubmit;
	
	@FindBy(xpath="/html/body/div[4]/span[3]/strong/div/img")
	WebElement dcclose;
	
	@FindBy(xpath="//*[@id=\"searchbox\"]")
	WebElement dcsearch;
	
	@FindBy(xpath="/html/body/div[2]/div[1]/div[3]/div/div/div[2]/form/div/button/img")
	WebElement searchbtn;
	
	@FindBy(xpath="/html/body/div[2]/div[2]/div[2]/div/div[2]/div[2]/div[2]/div/div[1]/a/img")
	WebElement bookclick;
	
	@FindBy(xpath="/html/body/div[2]/div[4]/div[1]/div[2]/div/div[6]/div/div[1]/a/img")
	WebElement addorikkal;
	
	@FindBy(xpath="//*[@id=\"AddCartForm\"]/div[2]/div[3]/div/div/div[3]/div[1]/img")
	WebElement addcart;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/div[3]/div/div/div[1]/a/img")
	WebElement dclogo;
	
	
	public PageClass(WebDriver driver) {
	this.driver=driver;
	
	PageFactory.initElements( driver,this);
	}

public void dlogin(){
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement dclogin = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Login')]")));
	
	dclogin.click();
}
////////Data Driven//////
                       
public void setvalue (String email, String password) {       
	dcemail.sendKeys(email);
	dcpassword.sendKeys(password);
}

public void loginbtn() {
	logbtn.click();
	}

////////Drop Down////////

public void welcome() {                                   
	 Actions a=new Actions(driver);
	 a.moveToElement(welcomemenu).click().perform();
	 a.click(myprofile).perform();
}

public void addres(String addres) {
	dcaddres.clear();
	dcaddres.sendKeys(addres);
}

public void city(String city) {
	dccity.clear();
	dccity.sendKeys(city);
}

public void pinco(String pincode) {
	dcpin.clear();
	dcpin.sendKeys(pincode);
	 JavascriptExecutor jc= (JavascriptExecutor)driver;
     jc.executeScript("window.scrollBy(0,250)", "");
}

public void dateofbirth() {
	 JavascriptExecutor jc= (JavascriptExecutor)driver;
     jc.executeScript("window.scrollBy(0,250)", "");
     dcdob.click();
     datePickMethod("June 2010","2");
}
///////Date Picker///////

private void datePickMethod(String expmnth, String expdate) {           
	while(true)
	{
		String month=driver.findElement(By.xpath("//*[@id=\"currM\"]")).getText();
		if(month.equals(expmnth))
		{
			break;
		}
		else
		{
			driver.findElement(By.xpath("//*[@id=\"prev\"]")).click();
		}
	}
	List<WebElement> dates=driver.findElements(By.xpath("//*[@id=\"profileUpdate\"]/div[4]/div/div[3]/div/table/tbody/tr[1]/td[4]/span"));
	for (WebElement temp:dates)
	{
		String datetext=temp.getText();
		if(datetext.equals(expdate))
		{
			temp.click();
			break;
		}
	}
}
public void submit() {
	dcsubmit.click();
}
public void close() {
	dcclose.click();
}
public void searchdc(String search) {
	dcsearch.sendKeys(search);
}
public void button() {
	searchbtn.click();
}
public void book() {
	bookclick.click();
}
public void orikkal() throws InterruptedException{                        
	JavascriptExecutor jc= (JavascriptExecutor)driver;
    jc.executeScript("window.scrollBy(0,500)", "");
   Thread.sleep(2000);
	addorikkal.click();
}
////////Add to Cart//////////

public void cart() throws InterruptedException {                   
	JavascriptExecutor jc= (JavascriptExecutor)driver;
    jc.executeScript("window.scrollBy(0,250)", "");
    Thread.sleep(2000);
	addcart.click();
	}
//////////Logo Verification//////////

public void logo() {                                              
	if(dclogo.isDisplayed())
	{
		System.out.println("logo is displayed");
	}
	else
	{
		System.out.println("logo is not displayed");
	}
	dclogo.click();
}

/////////////page Title////////////

public String pagetitle() {                                       
	return driver.getTitle();
	
}
public int linkCount() {
	List<WebElement> Li=driver.findElements(By.tagName("a"));
	return Li.size();
	
}




}










	

