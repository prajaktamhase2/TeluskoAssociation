package main;

import service.Java;
import service.SpringBootCourse;

public class LaunchApp {
	public static void main(String[] args) {
		Telusko telusko=new Telusko(new Java());
		
		//telusko.setCourse(new SpringBootCourse());
		
		Boolean status=telusko.buyTheCourse(2500.0);
				if(status)
					System.out.println("Course purchased successfully");
				else {
					System.out.println("Failed to buy the course");
				}
	}

}
