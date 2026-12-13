package pojo;


public class CreateUser {

	private String name;
	private String job;
	public CreateUser(String name, String job) {
		super();
		this.name = name;
		this.job = job;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the job
	 */
	public String getJob() {
		return job;
	}
	/**
	 * @param job the job to set
	 */
	public void setJob(String job) {
		this.job = job;
	}
	
	
	
	@Override
	public String toString() {
		return "CreateUser [name=" + name + ", job=" + job + "]";
	}
	
	
	

}
