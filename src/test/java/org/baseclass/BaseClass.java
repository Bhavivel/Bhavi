package org.baseclass;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import javax.security.auth.kerberos.KeyTab;


import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {
	
	public static WebDriver driver;
	public static Actions a;
	public static  Robot r ;
	public static  Alert b ;
	public static JavascriptExecutor js ;
	public static TakesScreenshot tk;
	public static Select s;

	// 1
	public static void browserLaunch() {
		 driver = new ChromeDriver();
		 
	}

//2
	public static void urlLanch(String url) {
		driver.get(url);
	}

//3
	public static void maximizeUrl() {
		driver.manage().window().maximize();

	}

//4
	public static void titleGet() {
		String title = driver.getTitle();
		System.out.println(title);
	}

//5
	public static void currentUrl() {
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
	}
//6
	public static void valuePass(WebElement element,String userText) {
		element.sendKeys(userText);
	}
//7
	public static void toClick(WebElement element) {
		element.click();
		
	}
//8
	public static void toQuite() {
		driver.quit();

	}
//9
	public static void toAttribute(WebElement element) {
		String attribute = element.getAttribute("value");
	}
//10
	public static void toText(WebElement element) {
		String text = element.getText();
		System.out.println(text);

	}
//11
	public static void toMoveToElement(WebElement element) {
		
		a=new Actions(driver);
		a.moveToElement(element).perform();
	}
//12
	
	public static void toDragAndDrop(WebElement source,WebElement dest) {
		 a = new Actions(driver);
		 a.dragAndDrop(source, dest);
		
		   
	}
//13
	public static void doubleClick(WebElement element) {
		a=new Actions(driver);
		a.doubleClick(element).perform();;

	}
//14
	public static void sendKeysActions(WebElement element ,String name) {
		a=new Actions(driver);
		a.sendKeys(element, name).perform();;
	}
	
//15
	public static void contextclick(WebElement element) {
		a=new Actions(driver);
		a.contextClick(element).perform();
		
	}
//16
	public static void keyEnter() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
	}
//17
	public static void keyTab() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		
	}
//18
	public static void keyControlPaste() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
	}
//19
	public static void keyControlCopy() throws AWTException {
			r=new Robot();
			r.keyPress(KeyEvent.VK_CONTROL);
			r.keyPress(KeyEvent.VK_C);
			r.keyRelease(KeyEvent.VK_CONTROL);
			r.keyRelease(KeyEvent.VK_C);
		}
//20
	public static void KeyShift() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_SHIFT);
		r.keyRelease(KeyEvent.VK_SHIFT);

	}
//21
	public static void KeyALt() throws AWTException {
		r=new Robot();
		r.keyPress(KeyEvent.VK_ALT);
		r.keyRelease(KeyEvent.VK_ALT);
	}
//22
	public static void KeyCapsLock() throws AWTException {
		r= new Robot();
		r.keyPress(KeyEvent.VK_CAPS_LOCK);
		r.keyRelease(KeyEvent.VK_CAPS_LOCK);
		
	}
//23
	public static void keyWindows() throws AWTException {
		r= new Robot();
		r.keyPress(KeyEvent.VK_WINDOWS);
		r.keyRelease(KeyEvent.VK_WINDOWS);		
	}
//24
	public static void keyDelete() throws AWTException{
		r= new Robot();
		r.keyPress(KeyEvent.VK_DELETE);
		r.keyRelease(KeyEvent.VK_DELETE);		
	}
//25
	public static void alertBox() {
	  b = driver.switchTo().alert();
}
//26
	public static void alertAccept() {
		  b = driver.switchTo().alert();
		  b.accept();
	 
}
 //27
	public static void alertDismiss() {
	   b = driver.switchTo().alert();
	   b.dismiss();	 
}
//28
	public static void alertSendKeys(WebElement element,String values) {
	   b = driver.switchTo().alert();
	   b.sendKeys(values);

}
//29
	public static void alertGetText() {
	   b = driver.switchTo().alert();
	   b.getText();	
}
//30
   public static void clickByJS(WebElement element) {
	   js = (JavascriptExecutor)driver;
	 
       js.executeScript("arguments[0].click();", element);
   }
//31
   public static void scrollToElement(WebElement element) {
	   js = (JavascriptExecutor)driver;
       js.executeScript("arguments[0].scrollToElement(true);", element);
   }
//32
   public static void scrollToBottom(WebElement element) {
	   js = (JavascriptExecutor)driver;
       js.executeScript("arguments[0].scrollToBottom(true);", element);
   }
//33
   public static void sendKeysByJS(WebElement element,String value) {
	   js = (JavascriptExecutor)driver;
	 
       js.executeScript("arguments[0].setAttribute('value',element)",js);
   }
//34
   
   public static void getScreenshot() {
	 tk =(TakesScreenshot)driver;
     File Source = tk.getScreenshotAs(OutputType.FILE);
     
		 
}
//35
   public static void switchToFrameString(String  value) {
       driver.switchTo().frame(value);
   }
//36
   public static void switchToFrameInt(int index) {
       driver.switchTo().frame(index);
   }
//37
   public static void switchToFrameWebelemnt(WebElement frameElement) {
       driver.switchTo().frame(frameElement);
   }
//38
   public static void switchToDefaultContent() {
       driver.switchTo().defaultContent();
   }
//39
   public static void switchToParentFrame() {
       driver.switchTo().parentFrame();
   }
//40
   public static void selectByVisibleText(WebElement element, String visibleText) {
       Select s = new Select(element);
       s.selectByVisibleText(visibleText);
   }
//41
   public static void selectByValue(WebElement element, String value) {
       Select select = new Select(element);
       select.selectByValue(value);
   }
//42
   public static void selectByIndex(WebElement element, int index) {
       Select select = new Select(element);
       select.selectByIndex(index);
   }
//43
   public static void deselectAll(WebElement element) {
       Select select = new Select(element);
       select.deselectAll();
   }
   
//44
   public static void deselectByVisibleText(WebElement element, String visibleText) {
       Select select = new Select(element);
       select.deselectByVisibleText(visibleText);
   }
//45
   public static void deselectByValue(WebElement element, String value) {
       Select select = new Select(element);
       select.deselectByValue(value);
   }
//46
   public static void deselectByIndex(WebElement element, int index) {
       Select select = new Select(element);
       select.deselectByIndex(index);
   }
 //47
   public static void implicitWait(long seconds) {
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
   }
   
  	
 		
 	}
