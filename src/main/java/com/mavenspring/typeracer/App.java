package com.mavenspring.typeracer;

import java.time.Duration;

import javax.sound.midi.Sequence;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class App implements Runnable
{
	private static WebElement inputBox = null;
	private static WebElement divWordBox = null;
	private static String st="";
	public void run() {
		// TODO Auto-generated method stub
		
	}
    public static void main( String[] args )
    {
    	WebDriver driver = new ChromeDriver();
    	driver.get("https://play.typeracer.com/");
    	
//    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    	WebElement enterRaceElement = null;
    	do {
    	try{enterRaceElement = driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div[1]/div[1]/table/tbody/tr[2]/td[2]/div/div[2]/div/div[1]/a"));
    	enterRaceElement.click();
    	System.out.println(enterRaceElement.getText());
    	}
    	catch(Exception e) {
    		System.out.println("Button not present");
    		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    		enterRaceElement=null;
    	}
    	}while(enterRaceElement==null);
    	System.out.println("Exited the loop");
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3000000));
    	
    	do {
    		try {
    			inputBox= driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div[1]/div[1]/table/tbody/tr[2]/td[2]/div/div[2]/div/table/tbody/tr[2]/td[3]/table/tbody/tr[2]/td/table/tbody/tr[2]/td/input"));
    			divWordBox=driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div[1]/div[1]/table/tbody/tr[2]/td[2]/div/div[2]/div/table/tbody/tr[2]/td[3]/table/tbody/tr[2]/td/table/tbody/tr[1]/td/table/tbody/tr[1]/td/div/div[1]"));
    			
    			 if(inputBox==null) {
    				System.out.println("Unable to get the input Box");
    			}
    			else if(divWordBox==null) {
    				System.out.println("Unable to fetch the element ibn the div");
    			}
    			else {
    				System.out.println("Got Both the fields");
    				System.out.println("Words in div Word Box"+ divWordBox.getText());
    			}
    		}
    		catch(Exception e) {
    			System.out.println("Error while getting feilds");
    			inputBox=null;
    			divWordBox=null;
    		}
    		
    	}while(inputBox==null||divWordBox==null);
    	while(divWordBox!=null) {
        	
        	try {
        		System.out.println("Word in wordBox  "+ divWordBox.getText());
        		String[] typingWordText=divWordBox.getText().split(" ");
//        		App thres=new App();
//        		Thread th=new Thread(thres);
        		
        		for(int i=0;i<typingWordText.length;i++) {
        			  try {
        	                Thread.sleep(1000); // Wait for 1 second
        	            } catch (InterruptedException e) {
        	                e.printStackTrace();
        	            }
        			CharSequence seq=typingWordText[i]+" ";
            		inputBox.sendKeys(seq);
            		
        		}
        		
        		
        		
        	}
        	catch (Exception ex) {
        		System.out.println("Error while typing");
//        		 try {
// 	                Thread.sleep(60000); // Wait for 1 second
// 	            } catch (InterruptedException e) {
// 	                e.printStackTrace();
// 	            }
//        		 divWordBox=null;
        		 
        		
        	}

    	}
    	 try {
              Thread.sleep(60000); // Wait for 1 second
          } catch (InterruptedException e) {
              e.printStackTrace();
          }
    	    	driver.quit();
    }

	
}
