package entity;

import java.util.Scanner;
public class Studentdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Student[] students = new Student[3];
		for (int i = 0; i < 3; i++) {
		     System.out.println("Enter details for Student " + (i + 1));
		     System.out.print("Enter Roll No: ");
		     int rollNo = sc.nextInt();
		     sc.nextLine(); 
		     System.out.print("Enter Name: ");
		     String name = sc.nextLine();
		     System.out.print("Enter Age: ");
		     int age = sc.nextInt();
	         sc.nextLine(); // consume newline
	         System.out.print("Enter Department: ");
	         String dept = sc.nextLine();
	         students[i] = new Student(rollNo, name, age, dept);
		     System.out.println();
		}
	    System.out.println("=== Student Details ===");
		for (Student s : students) {
		     s.displayStudent();
		}



	}

}
