package com.student;
import java.sql.Connection;
public class TestConnection {
public static void main(String arga[]) {
	Connection con=DBConnection.getConnection();
	if(con!=null) {
		System.out.println("JDBC Connection Successful");
	}else {
		System.out.println("Connection Failed");
	}
}
}