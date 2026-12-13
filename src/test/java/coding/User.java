package coding;


public class User{
	
	private String name;
	private int age;
	private String city;
	@Override
	public String toString() {
		return "User [name=" + name + ", age=" + age + ", city=" + city + "]";
	}
	public User(String name, int age, String city) {
		super();
		this.name = name;
		this.age = age;
		this.city = city;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	//getter
	//setter
	//to string 
	//construtor
	//parameteriased construtor 
	
//	
	
}
