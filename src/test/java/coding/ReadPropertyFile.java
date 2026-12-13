package coding;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ReadPropertyFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Properties pro=new Properties();
		InputStream fis=null;
		
		try {
			
			fis=new FileInputStream("config.properties");
			pro.load(fis);
			System.out.println(pro.getProperty("browser"));
		} catch (Exception e) {
			
			
			e.printStackTrace();
		}
		finally {
			if (fis!=null) {
				try {
					fis.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		}

	}

}
