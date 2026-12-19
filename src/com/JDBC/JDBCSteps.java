package com.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCSteps {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch79","root","root");
			Statement st=con.createStatement();
			String sql=("insert into employee values(11,'sita',40000)");
			int i =st.executeUpdate(sql);
			if(!(i==0)) {
				System.out.println("Rows are affected");
			}
			else {
				System.out.println("not returned");
			}
	
		

	}

}
