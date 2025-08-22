package Main;

import DAO.AdminDAOImpl;
import DAO.BookDAOImpl;
import java.util.Scanner;
import Connection.DBConnection;
import DAO.StudentDAOImpl;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDAOImpl obj = new BookDAOImpl(DBConnection.getConnection());
        AdminDAOImpl admin = new AdminDAOImpl(DBConnection.getConnection());
        StudentDAOImpl student = new StudentDAOImpl(DBConnection.getConnection());


        System.out.println("---------Library Management System--------");
        System.out.println("Please Login in as admin");

        boolean isAuthenticated = false;

        while(!isAuthenticated){
            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            if(admin.login(username, password)){
                isAuthenticated = true;
                System.out.println("✅ Login successful");
            }
            else{
                System.out.println("❌ Invalid Credientials. ");
                System.out.println("Try again or press 0 to exist..");

                int choose = sc.nextInt();
                sc.nextLine(); //consume newLine
                if(choose == 0){
                    System.out.println("Exist from that System!");
                    System.exit(0);
                }
            }
        }

        //Admin is now logged in, show book management menu
        while(true){
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. View Book By ID");
            System.out.println("4. Update Book");
            System.out.println("5. Remove book");
            System.out.println("-----Or you want to add student------");
            System.out.println("6. Add Student");
            System.out.println("7. View Student by ID");
            System.out.println("8. Update Student");
            System.out.println("9. Remove Student");
            System.out.println("10. Exit");

            System.out.println("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    obj.addBook();
                    break;
                case 2:
                    obj.getAllBooks();
                    break;
                case 3:
                    obj.getBookById();
                    break;
                case 4:
                    obj.updateBook();
                    break;
                case 5:
                    obj.removeBook();
                    break;
                case 6:
                    student.addStudent();
                    break;
                case 7:
                    student.getStudentbyId();
                    break;
                case 8:
                    student.updateStudent();
                    break;
                case 9:
                    student.removeStudent();
                    break;
                case 10:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice!!");
            }
        }

    }
}