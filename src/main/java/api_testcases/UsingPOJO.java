package api_testcases;

public class UsingPOJO {
	
	String name;
	String job;
	/**
	 * @param name
	 * @param job
	 */
	public UsingPOJO(String name, String job) {
		super();
		this.name = name;
		this.job = job;
	}
	/**
	 * 
	 */
	public UsingPOJO() {
		super();
	}
	@Override
	public String toString() {
		return "UsingPOJO [name=" + name + ", job=" + job + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getJob() {
		return job;
	}
	public void setJob(String job) {
		this.job = job;
	}
	

}
