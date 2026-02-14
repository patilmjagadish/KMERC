package com.via.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class Databaseutility {
	
	public static Connection Connectdatabase() throws SQLException
	{
	    Connection con = null;

        try {
            String url =
                "jdbc:sqlserver://DESKTOP-OMGE8E1\\SQLEXPRESS;" +
                "databaseName=TestDB;" +
                "encrypt=true;" +
                "trustServerCertificate=true;";

            

            con = DriverManager.getConnection(url);
            System.out.println("DB connected successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
	public static void main(String [] args) throws SQLException
	{
		Connectdatabase();
	}
		
	}
	


