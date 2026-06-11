package com.anudip.org;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc {

	public static void main(String[] args) {

		try {
			// Step2
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded...");

			// Step3
			String url = "jdbc:mysql://127.0.0.1:3306/mydb6594";
			String username = "root";
			String password = "NewStrongPassword123!";
			Connection con = DriverManager.getConnection(url, username, password);

			if (con != null) {
				System.out.println("Connection done..");
			} else {
				System.out.println("Not connected..");
			}

			//Step 4 Prepare a query statement to execute

			String query = "create table student(id int primary key, name varchar(50) not null)";
			PreparedStatement ps = con.prepareStatement(query);
			
			//Step5 Execute the query statement

			int rows = ps.executeUpdate();
			if(rows==0) {
				System.out.println("Table created..");
			}
			
			//Step6 close the connection
			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}