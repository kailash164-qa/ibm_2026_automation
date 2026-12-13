package coding;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ReadJSON {

	public static void main(String[] args) {
		User user = new User();
		user.setAge(30);
		user.setCity("pune");
		user.setName("kailash");

		System.out.println(user);

		ObjectMapper mapper = new ObjectMapper();
		try {
			mapper.writeValue(new File("output.json"), user);

			System.out.println("JSON is created ....");
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("Read the value from JSON");
		
		try {
			
			mapper.readValue(new FileReader("output.json"), User.class);
			System.out.println("reading value from json file:");
			System.out.println(user.getAge()+" "+user.getName()+" "+user.getCity());
			
		} catch (Exception e) {
			
		}
		
		
		
		
		
		
		

	}

}
