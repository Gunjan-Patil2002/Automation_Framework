package Utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseUtility {

	private Connection connection;
	private Statement statement;

	public void connect(String url, String username, String password) throws Exception {
		connection = DriverManager.getConnection(url, username, password);
		statement = connection.createStatement();
	}

	public ResultSet executeQuery(String query) throws Exception {
		return statement.executeQuery(query);
	}

	public int executeUpdate(String query) throws Exception {
		return statement.executeUpdate(query);
	}

	public void closeConnection() throws Exception {
		if (statement != null) statement.close();
		if (connection != null) connection.close();
	}
}
