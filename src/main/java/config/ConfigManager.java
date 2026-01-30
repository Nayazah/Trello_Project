package config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

	private Properties properties;
	private static ConfigManager instance;
	

	private static final String CONFIG_PATH = "src/test/resources/Config/";

	private ConfigManager() throws IOException {
		LoadProperties();
	}
	
	public static ConfigManager getInstance() throws IOException {
		
		if (instance == null) {
			synchronized (ConfigManager.class) {
				if(instance == null) {
					instance = new ConfigManager();
					
				}
				
			}
		}
		return instance;
		
	}

	private void LoadProperties() throws IOException {

		properties = new Properties();

		String env = System.getProperty("env", "dev");

		String filePath = CONFIG_PATH + env + ".properties";

		try {
			FileInputStream fis = new FileInputStream(filePath);
			properties.load(fis);

			System.out.println(" Loading the env = " + env);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Failed to load file" + filePath, e);

		}

	}
	
	public String getBaseurl() {
		return properties.getProperty("base.url");
		
	}
	
	public int getTimeout() {
		return Integer.parseInt(properties.getProperty("timeout"));
		
	}
}
