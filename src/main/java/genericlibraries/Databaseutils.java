package genericlibraries;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;
import com.mysql.cj.protocol.Resultset;

public class Databaseutils {
	
	Connection conn= null;
	
	ResultSet result =null;
	
	
	public void connetionToDB() throws SQLException
	{
		
		//resgister the database
		
		Driver driver = new Driver();
		DriverManager.registerDriver(driver);
		
		//get connection for database
		
		conn = DriverManager.getConnection(IPathConstants.dburl,IPathConstants.dbUsername,IPathConstants.dbPassword);
				
				
	}
	
	// create statement
	public ResultSet excutequery(String query) throws SQLException 
	{
		Statement state = conn.createStatement();
		
		//execute query
		
		 result = state.executeQuery(query);
		return result;
		
	}
	
	public int upadateQuery(String Query) throws SQLException {
		Statement state = conn.createStatement();
		int res = state.executeUpdate(Query);
		
		return res;
		
	}
	
	public void disconnectDB() throws SQLException
	{
		// close database connection
		conn.close();
		
	}

}
