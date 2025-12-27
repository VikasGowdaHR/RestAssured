package specBuilder;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteProperty {

	
	public void writeProperty(String key, String value) throws IOException
	{
		
		FileOutputStream fos = new FileOutputStream("./Property_file/output.properties",true);
		Properties p = new Properties();
		p.setProperty(key, value);
		p.store(fos, "data is written");
		
		
		
	}
	
	
	
}
