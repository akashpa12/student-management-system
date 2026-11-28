
package com.studentmanagement;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		boolean running = true;

		StudentDAO dao = new StudentDAO();

		while (running) {
			System.out.println("========== STUDENT MANAGEMENT SYSTEM ==========");
			System.out.println("1. Add Student");
			System.out.println("2. View Student");
			System.out.println("3. Search Student Detiles By Id");
			System.out.println("4. Update Student Detailes");
			System.out.println("5  Delete Student");
			System.out.println("6. Exit");
			System.out.println("Enter your choice.");
			int choice;

			if (sc.hasNextInt()) {
				choice = sc.nextInt();
				sc.nextLine();
			} else {
				System.out.println("Invalid Input. Please Enter Valid Number!");
				sc.nextLine();
				continue;
			}

			switch (choice) {
			case 1:

				String name = readValidName(sc);
				int age = readValidAge(sc);
				String course = readValidCourse(sc);
				String email = readValidEmail(sc);

				Student student = new Student(name, age, course, email);

				try {
					if (dao.addStudent(student)) {
						System.out.println("Student Details Add Successfully!.");
					} else {
						System.out.println("Filed To Add Student Detailes!.");
					}
				} catch (SQLException e) {
					System.out.println("DataBase Error " + e.getMessage());
				}
				break;

			case 2:
				System.out.println(" ========== STUDENT DETAILES ========== ");
				try {
					dao.getAllStudents();
				} catch (SQLException e) {
					System.out.println("DataBase Error " + e.getMessage());
				}

				break;

			case 3:
				System.out.println("Enter The User ID ");
				int id = readPositiveId(sc);

				try {
					dao.getStudentById(id);
					break;
				} catch (SQLException e) {
					System.out.println("DataBase Error " + e.getMessage());
					break;
				}

			case 4:
				System.out.println("Enter The Student Id For Updating");
				int updateId = readPositiveId(sc);

				try {
					if (!dao.studentExists(updateId)) {
						System.out.println("Student id not found!");
						break;
					}
				} catch (SQLException e) {
					System.out.println("DataBase Error " + e.getMessage());
					break;
				}
				String newName = readValidName(sc);
				int newAge = readValidAge(sc);
				String newCourse = readValidCourse(sc);
				String newEmail = readValidEmail(sc);

				try {
				if (dao.updateStudent(updateId, newName, newAge, newCourse, newEmail)) {
					System.out.println("Student Data Update Successfull!");
				} else {
					System.out.println("Failed To Update Student Detailes!");
				}
				}catch(SQLException e) {
					System.out.println("DataBase Error "+e.getMessage());
				}
				break;

			case 5:
				System.out.println("Enter The Id For Deleting Student");
				int deleteId = readPositiveId(sc);

				try {
					if (!dao.studentExists(deleteId)) {
						System.out.println("Student id not found!");
						break;
					}
				} catch (SQLException e) {
					System.out.println("DataBase Error " + e.getMessage());
					break;
				}

				System.out.println("Are you sure you want to delete this student detailes? (Y/N)");
				String confirm = sc.nextLine();

				if (confirm.equalsIgnoreCase("Y")) {
					
					try {
					if (dao.deleteStudent(deleteId)) {
						System.out.println("Delete Student Detailes Successfull!");
					} else {
						System.out.println("Failed Student Detailes Delete!");
					}
					}catch(SQLException e) {
						System.out.println("DataBase Error "+e.getMessage());
					}

				} else {
					System.out.println("Delete Operation Cancelled!");
				}

				break;

			case 6:
				System.out.println("Exit");
				running = false;
				break;
			default:
				System.out.println("Invalid choice.");
				break;

			}

		}
		sc.close();

	}

	public static int readPositiveId(Scanner sc) {
		while (true) {
			System.out.println("Enter Student Id ");

			if (sc.hasNextInt()) {
				int id = sc.nextInt();
				sc.nextLine();

				if (id > 0) {
					return id;
				} else {
					System.out.println("Id must be greater than zero!");
				}
			} else {
				System.out.println("Please Enter Number only!");
				sc.nextLine();
			}
		}
	}

	public static int readValidAge(Scanner sc) {
		while (true) {
			System.out.println("Enter Student Age");

			if (sc.hasNextInt()) {
				int age = sc.nextInt();
				sc.nextLine();

				if (age >= 1 && age <= 100) {
					return age;
				} else {
					System.out.println("Age must be between 1 and 100!");
				}
			} else {
				System.out.println("Please Enter Number only!");
				sc.nextLine();
			}
		}
	}

	public static String readValidName(Scanner sc) {
		while (true) {
			System.out.println("Enter Student Name");
			String name = sc.nextLine().trim();

			if (!name.isEmpty()) {
				return name;
			} else {
				System.out.println("Name Cannot be empty!");
			}
		}
	}

	public static String readValidEmail(Scanner sc) {
		while (true) {
			System.out.println("Enter Student Email");
			String email = sc.nextLine().trim();

			if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
				return email;
			} else {
				System.out.println("Please Enter Valid Email!");
			}
		}
	}

	public static String readValidCourse(Scanner sc) {
		while (true) {
			System.out.println("Enter Student Course");
			String course = sc.nextLine().trim();

			if (!course.isEmpty()) {
				return course;
			} else {
				System.out.println("Course cannot be empty!");
			}
		}
	}

}