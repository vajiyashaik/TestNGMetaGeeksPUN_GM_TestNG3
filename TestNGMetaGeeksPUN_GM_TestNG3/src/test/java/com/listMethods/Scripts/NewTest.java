package com.listMethods.Scripts;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;
//@Ignore
@Test
public class NewTest {
 
  public void Test1() {
	  System.out.println("Hello");
  }
  public void Test2() {
	  System.out.println("Hi");
	  
  }
  public void Apple() {
		 System.out.println("Apple");
		
	 }
 @Test(dependsOnMethods={"Test1"})
 public void Test3() {
	System.out.println("hru") ;
 }
 
 @Test
// public void Apple() {
//	 System.out.println("Apple");
//	
// }
 @Ignore
 @AfterSuite
 public void Grapes() {
	 System.out.println("Grapes");
 }
}
