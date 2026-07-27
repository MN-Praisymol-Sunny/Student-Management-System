package miniproject;
import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.ArrayList;

public class StudentDao {
	private static final String URL="jdbc:mysql://localhost:3307/student_management";
	private static final String USER="root";
	private static final String PASSWORD="Praisy@2056";
	
	public void addStudent(Student student) {
		String query="INSERT INTO students(name,age,course,grade) VALUES(?,?,?,?)";
		try (Connection con=DriverManager.getConnection(URL,USER,PASSWORD);
				PreparedStatement pt=con.prepareStatement(query)){
					pt.setString(1,student.getName());
					pt.setInt(2,student.getAge());
					pt.setString(3,student.getCourse());
					pt.setString(4,student.getGrade());
					pt.executeUpdate();
					System.out.println("Student added successfully!!!!!");
				}
				catch(SQLException e) {
					e.printStackTrace();
				}
	}
	
	public List<Student> getAllStudents(){
		List<Student> students=new ArrayList<>();
		String query="SELECT * FROM students";
					
		try (Connection con=DriverManager.getConnection(URL,USER,PASSWORD);
				Statement st=con.createStatement();
				ResultSet rs=st.executeQuery(query)){
					while(rs.next()) {
						students.add(new Student(
					rs.getInt("id"),
					rs.getString("name"),
					rs.getInt("age"),
					rs.getString("course"),
					rs.getString("grade")
					));
					}
		}
				catch(SQLException e) {
					e.printStackTrace();
				}
				return students;
	}
				
				public void updateStudent(int id,String course,String grade) {
					String query="UPDATE students SET course=?,grade=? WHERE id=?";
					try (Connection con=DriverManager.getConnection(URL,USER,PASSWORD);
							PreparedStatement pt=con.prepareStatement(query)){
								pt.setString(1,course);
								pt.setString(2,grade);
								pt.setInt(3,id);
								int rowsAffected=pt.executeUpdate();
								if(rowsAffected>0) {
								System.out.println("Student updated successfully!!!!!");
							}
								else {
									System.out.println("Student ID not found");
								}
					}
							catch(SQLException e) {
								e.printStackTrace();
							}
				}
							public void deleteStudent(int id) {
								String query="DELETE FROM students  WHERE id=?";
								try (Connection con=DriverManager.getConnection(URL,USER,PASSWORD);
										PreparedStatement pt=con.prepareStatement(query)){
											pt.setInt(1, id);
											int rowsAffected=pt.executeUpdate();
											if(rowsAffected>0) {
											System.out.println("Student deleted successfully!!!!!");
										}
											else {
												System.out.println("Student ID not found");
											}
								}
										catch(SQLException e) {
											e.printStackTrace();
										}
							}
										}
							
