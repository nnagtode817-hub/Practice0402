package Task290126;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Reader {

	Properties prop;
	
	public  Reader() throws IOException {
		prop = new Properties();
		
		BufferedReader br = new BufferedReader(new FileReader(".\\input.properties"));
		
		prop.load(br);
		}
	
	
	public  String getUsername() {
		return prop.getProperty("username");
		
	}
    public String getPassword() {
    	return prop.getProperty("password");
	}
	


	
}

	
	
