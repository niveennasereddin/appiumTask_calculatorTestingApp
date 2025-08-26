package appium_testing;

import org.openqa.selenium.By;

public class MathematicalCalculations extends parameters{
	public void subTwoNumbers(String num1, String num2) {
		if(num1 == null || num2 ==null) {
			System.out.println("Don't use null values");
		}
		driver.findElement(By.id("com.google.android.calculator:id/digit_"+num1)).click();
		driver.findElement(By.id("com.google.android.calculator:id/op_sub")).click();	
		driver.findElement(By.id("com.google.android.calculator:id/digit_"+num2)).click();
		driver.findElement(By.id("com.google.android.calculator:id/eq")).click();
	}
	
	public void multiTwoNumbers(String num1, String num2) {
		if(num1 == null || num2 ==null) {
			System.out.println("Don't use null values");
		}
		driver.findElement(By.id("com.google.android.calculator:id/digit_"+num1)).click();
		driver.findElement(By.id("com.google.android.calculator:id/op_mul")).click();	
		driver.findElement(By.id("com.google.android.calculator:id/digit_"+num2)).click();
		driver.findElement(By.id("com.google.android.calculator:id/eq")).click();
	}
	
	public void sqrtNumber(String num1) {
		if(num1 == null) {
			System.out.println("Don't use null values");
		}
		driver.findElement(By.id("com.google.android.calculator:id/op_sqrt")).click();	
		driver.findElement(By.id("com.google.android.calculator:id/digit_"+num1)).click();
		driver.findElement(By.id("com.google.android.calculator:id/eq")).click();
	}
	public void pwrTwoNumbers(String num1, String num2) {
		if(num1 == null || num2 ==null) {
			System.out.println("Don't use null values");
		}
		driver.findElement(By.id("com.google.android.calculator:id/digit_"+num1)).click();
		driver.findElement(By.id("com.google.android.calculator:id/op_pow")).click();	
		driver.findElement(By.id("com.google.android.calculator:id/digit_"+num2)).click();
		driver.findElement(By.id("com.google.android.calculator:id/eq")).click();
	}
	public void factorialNumber(String num1) {
		if(num1 == null) {
			System.out.println("Don't use null values");
		}
		driver.findElement(By.id("com.google.android.calculator:id/digit_"+num1)).click();
		driver.findElement(By.id("com.google.android.calculator:id/op_fact")).click();	
		driver.findElement(By.id("com.google.android.calculator:id/eq")).click();
	}
	
	

}
