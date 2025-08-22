package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentDAOImpl implements StudentDAO{

    Scanner sc = new Scanner(System.in);
    private Connection con;

    public StudentDAOImpl(Connection con){
        this.con = con;
    }
    public void addStudent(){

        System.out.println("Enter StudentId: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name of the Student: ");
        String name = sc.nextLine();

        System.out.println("Enter Email: ");
        String email = sc.nextLine();

        try{
            String query = "INSERT INTO Student(studentId, name, email) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);
            ps.setString(2, name);
            ps.setString(3, email);

            int affected_rows = ps.executeUpdate();
            if(affected_rows>0){
                System.out.println("Student register successfully");
            }
            else
                System.out.println("Failed to add new student");
        }
        catch(Exception E){
            E.printStackTrace();
        }

    }

    //get student by ID
    public void getStudentbyId(){
        System.out.println("Enter the StudentID which you want to get the Data of the Student");
        int studentId = sc.nextInt();

        try{
            String query = "SELECT * FROM Student WHERE studentId = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                System.out.println("StudentId: "+ rs.getInt("studentId"));
                System.out.println("Name: "+ rs.getString("name"));
                System.out.println("Email: "+rs.getString("email"));
                System.out.println();
            }
            else{
                System.out.println("Student does not exist!!"); //this bcz there is no data related to that student
                System.out.println();
            }
        }
        catch(SQLException E){
            E.printStackTrace();
        }
    }


    //remove student from database
    public void removeStudent(){
        System.out.println("Enter Student ID which you want to remove");
        int studentId = sc.nextInt();

        try{
            String query = "DELETE FROM Student WHERE studentId = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, studentId);

            int affected_row = ps.executeUpdate();
            if(affected_row> 0){
                System.out.println("Removed student Successfully");
            }
            else
                System.out.println("Failed!");
            System.out.println("Because there is no such Student");
        }
        catch (SQLException E){
            E.printStackTrace();
        }

    }

    //update student
    public void updateStudent(){

        System.out.println("EnterStudentId: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter Email: ");
        String email = sc.nextLine();

        try{
            String query = "UPDATE Student SET name = ?, email=? WHERE studentId= ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, studentId);

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Student Details updated successfully.");
            } else {
                System.out.println("Failed to update Student.");
            }
        }
        catch(Exception E){
            E.printStackTrace();
        }

    }
}
