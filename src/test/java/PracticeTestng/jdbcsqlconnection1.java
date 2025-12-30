package PracticeTestng;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class jdbcsqlconnection1 {

	public static void main(String[] args) throws SQLException {

		Driver driver = new Driver();		

		DriverManager.registerDriver(driver);

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3307/ranjith","root","root");

		Statement state = con.createStatement();

		state.executeUpdate("UPDATE emp SET city='Chennai' WHERE empID=100");
		state.executeUpdate("UPDATE emp SET city='Bangalore' WHERE empID=200");
		String query ="select * from emp;";

		ResultSet  result = state.executeQuery(query);
		System.out.println(result.getMetaData()+" ");
		while(result.next()) {
			System.out.println(result.getInt(1)+" "+result.getString(2)+" "+result.getString(3)+" "+result.getString(4));
		}

	}

}
