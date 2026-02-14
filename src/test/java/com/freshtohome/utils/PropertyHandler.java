package com.freshtohome.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyHandler {

	final static Properties props = new Properties();

	public static Properties getTestProps() {
		
		try (FileInputStream input = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties")) {
			
			props.load(input);
			return props;

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return (Properties) null;
	}
	}
