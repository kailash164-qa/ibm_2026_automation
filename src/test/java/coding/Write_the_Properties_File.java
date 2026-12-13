package coding;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Properties;

public class Write_the_Properties_File {
public static void main(String[] args) {
	//create the properties file 
	
	File file =new File("config.properties");
	OutputStream fos=null;
	Properties prop=new Properties();
	
	try {
		fos=new FileOutputStream(file);
		prop.setProperty("browser", "chrome");
		prop.store(fos, null);
		
		
	} catch (Exception e) {
		e.printStackTrace();
		
	}finally {
		if (fos!=null) {
			
			try {
				fos.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
	}
	
}
}
