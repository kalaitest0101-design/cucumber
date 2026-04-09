package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import constants.FrameworkConstants;

public class configReader {


	    private static Properties prop = new Properties();

	    static {
	        try (FileInputStream fis = new FileInputStream(FrameworkConstants.CONFIG_FILE_PATH)) {
	            prop.load(fis);
	        } catch (IOException e) {
	            throw new RuntimeException("Failed to load config file at: "
	                    + FrameworkConstants.CONFIG_FILE_PATH, e);
	        }
	    }

	    public static String get(String key) {
	        String value = prop.getProperty(key);

	        if (value == null) {
	            throw new RuntimeException("Key not found in config file: " + key);
	        }

	        return value.trim();
	    }
	}
