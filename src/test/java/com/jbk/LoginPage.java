package com.jbk;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

	public void LoginPage() {

		ChromeDriver driver = new ChromeDriver();

		driver.get("https://javabykiran.in/other/CC/register");
		driver.findElement(By.linkText("Login here")).click();

		WebElement btnLogin = driver.findElement(By.name("submit")); // locate submit button
//		String loginAttribute = btnLogin.getDomAttribute("class"); // get class attribute value
//		System.out.println(loginAttribute);// print attribute value in console
//
//		if (loginAttribute.equals("button")) {
//			System.out.println("Test case Pass");
//		} else {
//			System.out.println("Test case failed");
//		}
		boolean isdisplay = btnLogin.isDisplayed();
		if (isdisplay) {
			System.out.println("test case pass");
		} else {
			System.out.println("Test case failed");

			driver.quit();
		}
	}

}
