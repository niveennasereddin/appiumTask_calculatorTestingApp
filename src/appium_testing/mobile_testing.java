package appium_testing;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.util.Scanner;

//import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class mobile_testing extends parameters{
	
	MathematicalCalculations math = new MathematicalCalculations();

		@BeforeTest
		public void setup() {
			caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "Android");
			caps.setCapability(MobileCapabilityType.DEVICE_NAME, "MyPhone");
			caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "16");
			caps.setCapability(MobileCapabilityType.APP,System.getProperty("user.dir")+File.separator+"apps"+File.separator+"calculator.apk" );
		}
		
		@Test
		public void MyTest() throws MalformedURLException {
			var appiumServerUrl = URI.create("http://127.0.0.1:4723/wd/hub").toURL();
			driver = new AndroidDriver(appiumServerUrl, caps);
			Scanner sc = new Scanner(System.in);

		    System.out.println("Enter operation (sub, mul, sqrt, pwr, fact):");
		    String continueCalc = "y";

		    while (continueCalc.equalsIgnoreCase("y")) {
		        System.out.println("\nEnter operation (sub, mul, sqrt, pwr, fact):");
		        String operation = sc.nextLine().trim().toLowerCase();

		        switch (operation) {
		            case "sub":
		                System.out.print("Enter first number: ");
		                String subNum1 = sc.nextLine().trim();
		                System.out.print("Enter second number: ");
		                String subNum2 = sc.nextLine().trim();
		                math.subTwoNumbers(subNum1, subNum2);
		                break;

		            case "mul":
		                System.out.print("Enter first number: ");
		                String mulNum1 = sc.nextLine().trim();
		                System.out.print("Enter second number: ");
		                String mulNum2 = sc.nextLine().trim();
		                math.multiTwoNumbers(mulNum1, mulNum2);
		                break;

		            case "sqrt":
		                System.out.print("Enter number: ");
		                String sqrtNum = sc.nextLine().trim();
		                math.sqrtNumber(sqrtNum);
		                break;

		            case "pwr":
		                System.out.print("Enter base number: ");
		                String pwrNum1 = sc.nextLine().trim();
		                System.out.print("Enter exponent number: ");
		                String pwrNum2 = sc.nextLine().trim();
		                math.pwrTwoNumbers(pwrNum1, pwrNum2);
		                break;

		            case "fact":
		                System.out.print("Enter number: ");
		                String factNum = sc.nextLine().trim();
		                math.factorialNumber(factNum);
		                break;

		            default:
		                System.out.println("Invalid operation! Please type: sub, mul, sqrt, pwr, or fact.");
		                continue; // skip asking for another calculation if invalid
		        }

		        System.out.print("Do you want to perform another calculation? (y/n): ");
		        continueCalc = sc.nextLine().trim();
		    }

		    sc.close();
		    }
		
		@AfterTest
		public void MyAfterTest() {
			
		}
}
