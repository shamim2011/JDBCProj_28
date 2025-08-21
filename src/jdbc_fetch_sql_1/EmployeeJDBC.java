package jdbc_fetch_sql_1;

import java.util.*;
import java.sql.*;
public class EmployeeJDBC {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/myjdbcdb1";
		String username="root";
		String password="samim@25037samim@250370000";
		Connection con=null;
		Statement stmt=null;
		
		try {
			// 3 . Connection is established
			con=DriverManager.getConnection(url,username,password);
			System.out.println("Connection is establishment");
			stmt=con.createStatement();
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter your choice:");
			int choice=sc.nextInt();
			switch(choice) {
			case 1: 
				insert(stmt);
				break;
			case 2:
				update(stmt);
				break;
			case 3:
				delete(stmt);
				break;
			case 4:
				fetchData(stmt);
				break;
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}
	public static void insert(Statement stmt) throws Exception{
		String query="insert into employee values(1,'Korim',64000),(2,'Amit',43000)";
		stmt.execute(query);
		fetchData(stmt);
		System.out.println("Rows are inserted");
	}
	public static void update(Statement stmt) throws Exception{
		String query="update employee set name='Sam' where emp_id=2";
		stmt.executeUpdate(query);
		fetchData(stmt);
		System.out.println("Rows are updated");
	}
	public static void delete(Statement stmt) throws Exception{
		String query="delete from employee where emp_id=2";
		stmt.executeUpdate(query);
		fetchData(stmt);
		System.out.println("Rows are deleted");
	}
	public static void fetchData(Statement stmt) throws Exception{
		String query="select * from employee";
		ResultSet rs =stmt.executeQuery(query);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
		}
		
	}
}






