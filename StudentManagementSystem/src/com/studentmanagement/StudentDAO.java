package com.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class StudentDAO {
	public boolean addStudent(Student student) throws SQLException {
		
		String sql = "insert into students(name,age,course,email) values(?, ?, ?, ?)";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, student.getName());
			ps.setInt(2, student.getAge());
			ps.setString(3, student.getCourse());
			ps.setString(4, student.getEmail());
			
			
			int rows = ps.executeUpdate();
			
			return rows > 0;
			
			
		}
		
		
	}
	
	
	public void getAllStudents() throws SQLException {
		
		String sql = "select * from students";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()){
			
			while(rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				int age = rs.getInt("age");
				String course = rs.getString("course");
				String email = rs.getString("email");
				
				
				System.out.println("Id: "+id);
				System.out.println("Name: "+name);
				System.out.println("Age: "+age);
				System.out.println("Course: "+course);
				System.out.println("Email: "+email);
				System.out.println("...................................");
			}	
		}
	}
	
	
	public void getStudentById(int studentId) throws SQLException {
		String sql = "select * from students where id = ?";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setInt(1, studentId);
			
			try(ResultSet rs = ps.executeQuery()){
				if(rs.next()) {
					System.out.println("Id: "+rs.getInt("id"));
					System.out.println("Name: "+rs.getString("name"));
					System.out.println("Age: "+rs.getInt("age"));
					System.out.println("Course: "+rs.getString("course"));
					System.out.println("Email: "+rs.getString("email"));
				}else {
					System.out.println("Student not found!");
				}
			}
			
		}
	}
	
	public boolean updateStudent(int id,String name,int age,String course,String email) throws SQLException {
		String sql = "update students set name = ? , age = ?, course = ?, email = ? where id = ?";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, course);
			ps.setString(4, email);
			ps.setInt(5, id);
			
			int rows = ps.executeUpdate();
			return rows > 0;
		}
	}
	
	
	
	public boolean deleteStudent(int id) throws SQLException {
		String sql = "delete from students where id = ?";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			
			return rows > 0;
		}
	}
	
	
	
	public boolean studentExists(int id) throws SQLException {
		String sql = "select 1 from students where id = ?";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setInt(1, id);
			
			try(ResultSet rs = ps.executeQuery()){
				return rs.next();
			}
		}
	}


	

}
