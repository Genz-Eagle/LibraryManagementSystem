package DAO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.PreparedStatement;

public class BookDAOImpl implements BookDAO{
    Scanner sc = new Scanner(System.in);
    private Connection con;

    public BookDAOImpl(Connection con){
        this.con = con;
    }

    //----------------method for add New Book-------------
    public void addBook(){
        System.out.println("Enter BookId: ");
        int bookId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter BookName: ");
        String bookName = sc.nextLine();

        System.out.println("Enter Author: ");
        String author = sc.nextLine();

        System.out.println("Enter Copies: ");
        int copies = sc.nextInt();

        try{
            String query = "INSERT INTO books(bookId, bookName, author, copies) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookId);
            ps.setString(2, bookName);
            ps.setString(3, author);
            ps.setInt(4, copies);

            int affectedRows = ps.executeUpdate();
            if(affectedRows>0){
                System.out.println("Successfull add new book");
            }
            else
                System.out.println("Failed to add new book");
        }
        catch(Exception E){
            E.printStackTrace();
        }

    }

    //---------------Method to get all books----------
    public void getAllBooks(){
        try{
            String query = "SELECT * FROM books";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.print(rs.getInt("bookId") + " | " + rs.getString("bookName")+" | ");
                System.out.println(rs.getString("author")+ " | " + rs.getInt("copies"));
                System.out.println("---------------------------------");
            }

        }
        catch(Exception E){
            E.printStackTrace();
        }

    }

    //--------------------Method to get book by id--------------

    public void getBookById(){
        System.out.println("Enter BookId which you want to get: ");
        int bookId = sc.nextInt();

        try{
            String query = "Select * FROM books WHERE bookId = ? ";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                System.out.print(rs.getInt("bookId") + " | " + rs.getString("bookName")+" | ");
                System.out.println(rs.getString("author")+ " | " + rs.getInt("copies"));
                System.out.println();
            }
            else {
                System.out.println("Book Not Found!");
                System.out.println();
            }

        }
        catch(Exception E){
            E.printStackTrace();
        }
    }
//----------------method for remove book------------------------
    public void removeBook(){
        System.out.println("Enter BookId which you want to remove: ");
        int bookId = sc.nextInt();

        try{
            String query = "DELETE FROM books WHERE bookId = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookId);
            int affectedRows = ps.executeUpdate();
            if(affectedRows>0){
                System.out.println("Successfully Removed book");
            }
            else{
                System.out.println("Failed!");
                System.out.println("Because there is no such Book");
            }
        }
        catch(Exception E){
            E.printStackTrace();
        }
    }

    //----------method for Update book-----------------
    public void updateBook(){
        System.out.println("Enter BookId you want to update: ");
        int bookId = sc.nextInt();
        sc.nextLine();// consume leftover newLine

        System.out.println("Enter new Book Name: ");
        String newBookName = sc.nextLine();

        System.out.println("Enter new Author Name: ");
        String newAuthor = sc.nextLine();

        System.out.println("Enter new Number of Copies: ");
        int newCopies = sc.nextInt();

        try {
            String query = "UPDATE books SET bookName = ?, author=?, copies=? WHERE bookId= ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, newBookName);
            ps.setString(2, newAuthor);
            ps.setInt(3, newCopies);
            ps.setInt(4, bookId);

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Book updated successfully.");
            } else {
                System.out.println("Failed to update book.");
            }
        }
        catch (Exception E) {
            E.printStackTrace();
        }
    }
}
