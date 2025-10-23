package com.cliniv.app.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ClinivProperty {
	
	private static ClinivProperty instance = new ClinivProperty();
	private Properties properties;
	
	private ClinivProperty()
	{
		InputStream is = this.getClass().getResourceAsStream("Configuration.properties");
		properties = new Properties();
		try {
			properties.load(is);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static ClinivProperty getInstance()
	{
		return instance;
	}
	
	public String getProperties(String key)
	{
		return properties.getProperty(key);
	}

}
