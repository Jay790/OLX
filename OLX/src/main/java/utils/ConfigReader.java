package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    Properties prop;

    public ConfigReader() {

        try {

            FileInputStream fis =
            new FileInputStream("src/main/resources/config.properties");

            prop = new Properties();
            prop.load(fis);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public String getBrowser() {

        return prop.getProperty("browser");
    }

    public String getURL() {

        return prop.getProperty("url");
    }

    public int getTimeout() {

        return Integer.parseInt(prop.getProperty("timeout"));
    }
}



public class ConfigReader{
	Properties prop;
	 
	public ConfigReader(){
		try {
		FileInputStream fis =new FileInputStream("src/main/resources/config.properties");
		
		prop=new Properties();
		prop.load(fis);
	} catch(Exception e) {
		e.printStackTrace();
	}
}
	public String getBrowser() {
		return prop.getProperty("browser");
		
	}
	public String getUrl() {
		return prop.getProperty("url");
		
	}
	
	public String getTimeout() {
		return Interger.parseInt(prop.getProperty("timeout"));
		
	}
	
}
	