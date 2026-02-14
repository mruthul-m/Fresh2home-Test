package com.freshtohome.test;

import org.testng.annotations.Test;

public class HomePage extends Hooks{
	
	@Test
	public void testHome() {
		
		String title = driver.getTitle();
		System.out.println(title);
	}

}
