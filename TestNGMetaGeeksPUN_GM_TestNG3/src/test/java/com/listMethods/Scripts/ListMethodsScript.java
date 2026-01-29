package com.listMethods.Scripts;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.ListMethods.Libtest.listMethods;
public class ListMethodsScript {
	
	listMethods obj=new listMethods();
	boolean exp=true;
	Object expArr[]= {11,12,13,14,15,16};
  @Test
  public void f() {
	  List<String>test1=Arrays.asList("Pune","Mumbai","Coimbatore","Salem");
	 // List<String>test2=Arrays.asList("Pune1","Mumbai1","Coimbatore1","Salem1");
	  boolean res=obj.ArrayListTest(test1);
	  System.out.println(res);
	  Assert.assertEquals(res,exp);
  }
  
  @Test
  public void f1() {
	  List<Integer> arr1=Arrays.asList(11,12,13,14,15,16);
	  Object act[]=((listMethods) obj).ConvertListToArray(arr1);
	  Assert.assertEquals(act, expArr);
  }
  
 
}
