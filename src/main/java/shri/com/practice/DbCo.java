package shri.com.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DbCo {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("1.load dirvaer class...");
			Connection connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/bach_1345_1",
			    "root",
			    "Bappa@");
			System.out.println("connection set");
			String query= "select*from emp1";
			System.out.println("3.create required statement...");
			Statement statement=connection.createStatement();
			System.out.println("4.prepare required sql staement..");
			ResultSet resultSet=statement.executeQuery(query);
			System.out.println("5.sub,it query..");
			
			while(resultSet.next()) {
				System.out.println("id+"+resultSet.getInt(1));
				System.out.println("name: "+resultSet.getString(2));
				System.out.println("age: "+resultSet.getInt(3));
				System.out.println("city"+resultSet.getString(4));
			}
			

	}catch(ClassNotFoundException e) {
			System.out.println(e);
		}
	catch(SQLException e) {
		System.out.println(e);
	}
	}
	

	}
