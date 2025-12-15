package testpckg;



import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import basepckg.BaseClass;
import pagepckg.PageClass;
import utilpckg.ExcelClass;



public class TestClass extends BaseClass{
	@Test
	public void login() throws InterruptedException {
		PageClass ob=new PageClass(driver);
		String xl="C:\\Users\\USER\\Desktop\\DCproject.xlsx";
		String sheet="sheet1";
		int rowcount=ExcelClass.getRowCount(xl, sheet);
		for(int i=1;i<=rowcount;i++)
		{
			
			String username=ExcelClass.getcellValue(xl, sheet, i, 0);
			
			String pswd=ExcelClass.getcellValue(xl, sheet, i, 1);
			
			ob.dlogin();
			ob.setvalue(username, pswd);
			ob.loginbtn();
			ob.welcome();
			ob.addres("koolichalHouse ,kaithachal,(po)mangattidam");
			ob.city("kannur");
			ob.pinco("670643");
			ob.dateofbirth();
			ob.submit();
			ob.close();
			driver.navigate().back();
			driver.navigate().back();
			Thread.sleep(3000);
			ob.searchdc("Rathri 12-nu Shesham");
			ob.button();
			driver.navigate().back();
			Thread.sleep(3000);
			ob.orikkal();
			ob.cart();
			ob.logo();
			String actutitl=ob.pagetitle();
			String exptitle="Buy Malayalam Books – Latest Malayalam Books online India, Kerala";
			Assert.assertEquals(actutitl, exptitle);
			System.out.println("Title successfully verifyed=" +actutitl);
		
		int linkcount=ob.linkCount();
		
		System.out.println("Number of links ="+linkcount);
		}
	}
		@AfterTest
		public void close() {
			driver.close();
		}
		
	

			
			
			
			
			
			
			
			
		
	}



