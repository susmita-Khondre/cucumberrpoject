package com.SelDemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAssert {
		
		    @Test
	    public void testHardAssert() {
	
	        System.out.println("Test Started");
		
	        Assert.assertEquals(10, 20, "Values are  not equal");
	        Assert.assertTrue(true);//pass
	        Assert.assertFalse(false);//pass
	        
	        // This line will NOT execute if assertion fails
		        System.out.println("Test Completed");
	    }
		        @Test
		        public void testSoftAssert() {
		    	        SoftAssert softAssert = new SoftAssert();
		    	       
		    	        softAssert.assertEquals(20, 20, "Value are matching");//pass
		    	        softAssert.assertTrue(false, "Condition is false");//fail
		    	        
		    	
		    	        // VERY IMPORTANT
		    	        softAssert.assertAll();
		    	    }
		    	}

		

	

