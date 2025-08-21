package jdbc_fetch_sql_1;
import java.sql.*;
import java.util.*;
public class EmployeeJDBC_2 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/myjdbcdb1";
		String username="root";
		String password="samim@25037samim@250370000";
		String query="insert into employee values(?,?,?)"; //PlaceHolders
		try {
			Connection con=DriverManager.getConnection(url,username,password);
			System.out.println("Connection is established");
			PreparedStatement pstmt=con.prepareStatement(query);
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the employee id:");
			int emp_id=sc.nextInt();
			System.out.println("Enter the employee name:");
			String name=sc.next();
			System.out.println("Enter the employee salary:");
			int salary=sc.nextInt();
			pstmt.setInt(1, emp_id);
			pstmt.setString(2, name);
			pstmt.setInt(3, salary);
			pstmt.execute();
			System.out.println("Rows are inserted");
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
