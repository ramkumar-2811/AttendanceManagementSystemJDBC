package com.attendance.main;
import java.util.Scanner;

import com.attendance.dao.AttendanceDAO;
import com.attendance.model.Student;

public class MainApp {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        AttendanceDAO dao = new AttendanceDAO();

	        while (true) {
	            System.out.println("\n--- Attendance System ---");
	            System.out.println("1. Mark Attendance");
	            System.out.println("2. View Attendance");
	            System.out.println("3. Calculate Percentage");
	            System.out.println("4. Exit");

	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    sc.nextLine(); // clear buffer
	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Date (YYYY-MM-DD): ");
	                    String date = sc.nextLine();

	                    System.out.print("Enter Status (Present/Absent): ");
	                    String status = sc.nextLine();

	                    Student s = new Student(name, date, status);
	                    dao.markAttendance(s);
	                    break;

	                case 2:
	                    dao.viewAttendance();
	                    break;

	                case 3:
	                    sc.nextLine();
	                    System.out.print("Enter Name: ");
	                    String studentName = sc.nextLine();
	                    dao.calculatePercentage(studentName);
	                    break;

	                case 4:
	                    System.exit(0);
	                    break;

	                default:
	                    System.out.println("Invalid Choice!");
	            }
	        }

	}

}
