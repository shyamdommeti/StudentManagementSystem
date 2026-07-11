package com.student;

import java.sql.*;

public class StudentDAO {
    public void addStudent(Student student){
        String sql = "insert into student(id, name, age, course, email)values(null, ?, ?, ?, ?)";
        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ) {
            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getCourse());
            ps.setString(4, student.getEmail());
            int row = ps.executeUpdate();
            if (row > 0){
                System.out.println("Student added successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void viewStudents(){
        String sql = "select all * from student";
        try(
                Connection con = DBConnection.getConnection();
                Statement stat = con.createStatement();
                ResultSet rs = stat.executeQuery(sql);
                ) {
            while (rs.next()){
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"),
                        rs.getString("email")
                );
                System.out.println(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void searchStudent(int id){
        String sql = "select * from student where id = ?";
        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("course"),
                        rs.getString("email")
                );
                System.out.println(student);
            }
            else{
                System.out.println("Student not found.");
            }
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateStudent(Student student){
        String sql = "update student set name = ?, age = ?, course = ?, email = ? where id = ?";
        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getCourse());
            ps.setString(4, student.getEmail());
            ps.setInt(5, student.getId());
            int row = ps.executeUpdate();
            if (row > 0){
                System.out.println("Student updated successfully.");
            }
            else{
                System.out.println("Student not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deleteStudent(int id){
        String sql = "delete from student where id = ?";
        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ) {
            ps.setInt(1, id);
            int row = ps.executeUpdate();
            if (row > 0){
                System.out.println("Student deleted successfully.");
            }
            else{
                System.out.println("Student not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
