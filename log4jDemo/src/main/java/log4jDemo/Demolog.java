package log4jDemo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Demolog {

    private static final Logger logger = LogManager.getLogger(Demolog.class);

    public static void main(String[] args) {
    	System.out.println("Hello world");
        logger.info("This is info");
        logger.trace("THis id trace");
        logger.debug("This id debug");
    }
}