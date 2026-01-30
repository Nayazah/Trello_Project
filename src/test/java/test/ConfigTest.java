package test;

import java.io.IOException;

import org.testng.annotations.Test;

import config.ConfigManager;


public class ConfigTest {

	@Test
	
	public void Verifyconfigloaded() throws IOException {
		
		ConfigManager config =  ConfigManager.getInstance();
		
		System.out.println("Base url = " + config.getBaseurl());
		System.out.println("Timeout = " + config.getTimeout());
		
		
	}
	
}
