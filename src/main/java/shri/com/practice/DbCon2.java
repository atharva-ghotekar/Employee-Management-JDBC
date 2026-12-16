
package shri.com.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DbCon2 {

	private static String driverClass = "com.mysql.cj.jdbc.Driver";
	private static String databaseUrl = "jdbc:mysql://localhost:3306/";
	private static String datbaseName = "employe_db";
	private static String databaseUsername = "root";
	private static String databsaePassword = "Bappa_1234";

	private static Connection connection = null;
	private static Statement statement = null;
	private static ResultSet resultSet = null;
	private static PreparedStatement preparedStatement = null;

	Scanner sc = new Scanner(System.in);

	// for close
	private void closeConnection() {

		try {

			if (resultSet != null) {
				resultSet.close();
			}

			if (preparedStatement != null) {
				preparedStatement.close();
			}

			if (statement != null) {
				statement.close();
			}

			if (connection != null) {
				connection.close();
			}

		} catch (SQLException e) {
			e.printStackTrace();

		} finally {

			resultSet = null;
			preparedStatement = null;
			statement = null;
			connection = null;
		}
	}

	// for open
	private void openConnection() {

		try {

			Class.forName(driverClass);

			connection = DriverManager.getConnection(databaseUrl + datbaseName, databaseUsername, databsaePassword);

		} catch (SQLException e) {
			System.out.println(e);

		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}
	}

	// accept employee
	public void acceptEmployee() {

		System.out.print("Enter ID: ");
		int id = sc.nextInt();

		System.out.print("Enter Age: ");
		int age = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Name: ");
		String name = sc.nextLine();

		System.out.print("Enter City: ");
		String city = sc.nextLine();

		System.out.print("Enter Department: ");
		String dev = sc.nextLine();

		Employe e = new Employe();

		e.setId(id);
		e.setName(name);
		e.setAge(age);
		e.setCity(city);
		e.setDev(dev);

		addEmp(e);
	}

	// for get all data
	public void getAll() {

		String query = "select * from employe_db";

		try {

			openConnection();

			if (connection == null)
				return;

			statement = connection.createStatement();

			resultSet = statement.executeQuery(query);

			while (resultSet.next()) {

				System.out.println("----------------");
				System.out.println("Id: " + resultSet.getInt(1));
				System.out.println("Name: " + resultSet.getString(2));
				System.out.println("Age: " + resultSet.getInt(3));
				System.out.println("City: " + resultSet.getString(4));
				System.out.println("Depart: " + resultSet.getString(5));
			}

		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			closeConnection();
		}
	}

	// insert
	public void addEmp(Employe emp) {

		String query = "insert into employe_db values(?,?,?,?,?)";

		try {

			openConnection();

			if (connection == null)
				return;

			preparedStatement = connection.prepareStatement(query);

			preparedStatement.setInt(1, emp.getId());
			preparedStatement.setString(2, emp.getName());
			preparedStatement.setInt(3, emp.getAge());
			preparedStatement.setString(4, emp.getCity());
			preparedStatement.setString(5, emp.getDev());

			int row = preparedStatement.executeUpdate();

			if (row > 0) {
				System.out.println("inserted...");
			} else {
				System.out.println("not inserted...");
			}

		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			closeConnection();
		}
	}

	// update
	public void updateEmp(Employe emp, int id, String name, int Age, String city, String dev) {

		String query = "update employe_db set name=?, age=?, city=?, dev=? where id=?";

		try {

			openConnection();

			if (connection == null)
				return;

			preparedStatement = connection.prepareStatement(query);

			preparedStatement.setString(1, name);
			preparedStatement.setInt(2, Age);
			preparedStatement.setString(3, city);
			preparedStatement.setString(4, dev);
			preparedStatement.setInt(5, id);

			int row = preparedStatement.executeUpdate();

			if (row > 0) {
				System.out.println("Updated...");
			} else {
				System.out.println("Employee not found...");
			}

		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			closeConnection();
		}
	}

	// delete
	public void deleteEmployee(int id) {

		String query = "DELETE FROM employe_db WHERE id=?";

		try {

			openConnection();

			if (connection == null)
				return;

			preparedStatement = connection.prepareStatement(query);

			preparedStatement.setInt(1, id);

			int result = preparedStatement.executeUpdate();

			if (result > 0) {
				System.out.println("Employee Deleted Successfully");
			} else {
				System.out.println("Employee ID Not Found");
			}

		} catch (SQLException ex) {
			ex.printStackTrace();

		} finally {
			closeConnection();
		}
	}

	// options
	public void options() {

		int choice;

		do {

			System.out.println("\n------ EMPLOYEE MENU ------");
			System.out.println("1. Add Employee");
			System.out.println("2. Show All Employee");
			System.out.println("3. Update Employee");
			System.out.println("4. Delete Employee");
			System.out.println("5. Exit");

			System.out.print("Enter Choice: ");

			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:
				acceptEmployee();
				break;

			case 2:
				getAll();
				break;

			case 3:

				System.out.print("Enter ID: ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter New Name: ");
				String name = sc.nextLine();

				System.out.print("Enter New Age: ");
				int age = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter New City: ");
				String city = sc.nextLine();

				System.out.print("Enter New Department: ");
				String dev = sc.nextLine();

				Employe emp = new Employe();

				updateEmp(emp, id, name, age, city, dev);

				break;

			case 4:

				System.out.print("Enter Employee ID: ");
				int deleteId = sc.nextInt();

				deleteEmployee(deleteId);

				break;

			case 5:
				System.out.println("Thank You!");
				break;

			default:
				System.out.println("Invalid Choice!");
			}

		} while (choice != 5);
	}
}
