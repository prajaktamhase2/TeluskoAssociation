package service;

public class SpringBootCourse implements ICourse {

	public Boolean getTheCourse(Double amount) {
		System.out.println("SpringBoot Course purchased and the price paid is " + amount);
		return true;
	}

}
