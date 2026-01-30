package test;

import org.apache.log4j.Logger;

 

public class RestFWlogs {
	
private static Logger log = Logger.getLogger(RestFWlogs.class);
	
	public static void starttestcase(String testname) {
		
		log.info("*******************************************************");
		log.info("*******************************************************");
		log.info("*************"+ testname+"**************");
		log.info("*******************************************************");
		log.info("*******************************************************");
	}
	
	
public static void endtestcase() {
		
		log.info("*******************************************************");
		log.info("*******************************************************");
		log.info("************* **************");
		log.info("*******************************************************");
		log.info("*******************************************************");
	}
	

public static void info(String message) {
	log.info(message);
	
}

public static void warn(String message) {
	log.warn(message);
	
}
	
public static void error(String message) {
	log.error(message);
	
}

public static void fatal(String message) {
	log.fatal(message);
	
}

public static void debug(String message) {
	log.debug(message);
	
}
	

}
