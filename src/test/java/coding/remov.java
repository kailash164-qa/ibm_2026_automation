package coding;

public class remov {
	
	public static void main(String[] args) {
		
		
		//remove duplicate from string 
		String str="kailash";
		String remv="";
		
		for(char ch:str.toCharArray()) {
			
			if (!remv.contains(ch+"")) {
				remv=remv+ch;
				
				
			}
			
		}
		
		
		System.out.println(remv);
	}

}
