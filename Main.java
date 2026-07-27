package miniproject;

import java.util.List;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		StudentDao dao=new StudentDao();
		Scanner scanner=new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("---Student Management System----");
			System.out.println("1.Add Student");
			System.out.println("2.View All Students");
			System.out.println("3.Update Student");
			System.out.println("4.Delete Student");
			System.out.println("5.Exit");
			System.out.println("Enter your choice");
			choice=scanner.nextInt();
			switch(choice) {
			case 1:
				scanner.nextLine();
				System.out.println("Enter Name:");
				String name=scanner.nextLine();
				System.out.println("Enter Age:");
				int age=scanner.nextInt();
				System.out.println("Enter course:");
				scanner.nextLine();
				String course=scanner.nextLine();
				System.out.println("Enter Grade:");
				String grade=scanner.nextLine();
				
				dao.addStudent(new Student(name,age,course,grade));
				break;
				
			case 2:
				List<Student> students=dao.getAllStudents();
				System.out.println("---Student List----");
				for(Student s: students) {
					System.out.println("ID:" +s.getId() +"|Name:" +s.getName() +"|Age:" +s.getAge() + "| Course:" +s.getCourse() + "|Grade:" +s.getGrade());
				}
				break;
				
			case 3:
				System.out.println("Enter Student ID to update:");
				int updateId=scanner.nextInt();
				scanner.nextLine();
				System.out.println("Enter New course:");
				String newCourse=scanner.nextLine();
				System.out.println("Enter New Grade:");
				String newGrade=scanner.nextLine();
				
				dao.updateStudent(updateId, newCourse, newGrade);
				break;
				
			case 4:
				System.out.println("Enter Student to delete:");
				int deleteId=scanner.nextInt();
				dao.deleteStudent(deleteId);
				break;
				
			case 5:
				System.out.println("Exiting application. Goodbye!!!");
				break;
				
			default:
				System.out.println("Invalid choice .Please try again.");
				
				
			}
		}while(choice!=5);
		scanner.close();
	}
	

}
