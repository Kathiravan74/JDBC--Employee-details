import java.sql.*;
import java.util.Scanner;

public class Employee_Details {
    public static void main(String[] args) throws SQLException {
      String user="root";
      String pass="root";
      String url="jdbc:mysql://localhost:3306/book";
        System.out.println("The Employee details consists of name , age , salary");
      Connection con=DriverManager.getConnection(url,user,pass);
        Scanner a=new Scanner(System.in);
        while(true){
            System.out.println("Menu");
            System.out.println("1.Insert the new user");
            System.out.println("2.print the data");
            System.out.println("3.Update the user salary");
            System.out.println("4.Delete the user ");
            System.out.println("5.Exit");
            System.out.println("Enter your choice : ");
            int choice=a.nextInt();
            switch(choice){

                case 1:{
                    a.nextLine();
                    String query="insert into datas values(?,?,?)";
                    PreparedStatement ps= con.prepareStatement(query);
                    System.out.println("Enter the user Name");
                    ps.setString(1,a.nextLine());
                    System.out.println("Enter the age");
                    ps.setInt(2,a.nextInt());
                    System.out.println("Enter the salary of the user");
                    ps.setInt(3,a.nextInt());
                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        System.out.println(" User deleted successfully!");
                    } else {
                        System.out.println(" No user found with that name.");
                    }
                    break;
                }
                case 2:{
                    System.out.println("The details of database : ");
                    String query="select * from datas";
                    Statement s=con.createStatement();
                    ResultSet ans=s.executeQuery(query);
                    while(ans.next()){
                        System.out.println("***********************************");
                        System.out.println("User-Name : "+ans.getString(1));
                    System.out.println("User-Age : "+ans.getInt(2));
                    System.out.println("User-salary : "+ans.getInt(3));
                        System.out.println("***********************************");}
                    break;
                }
                case 3:
                {
                    a.nextLine();
                    System.out.println("Update the user details");
                    String query="update datas set sal=? where name=?";
                    System.out.println("Enter user name : ");
                    String names=a.nextLine();
                    System.out.println("Enter the user new salary");
                    int salary=a.nextInt();
                    PreparedStatement ps= con.prepareStatement(query);
                    ps.setInt(1,salary);
                    ps.setString(2,names);
                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        System.out.println(" User deleted successfully!");
                    } else {
                        System.out.println(" No user found with that name.");
                    }
                    break;
                }
                case 4:{
                    a.nextLine();
                    System.out.println("Delete the user details");
                    String user_name=a.nextLine();
                    String query="delete from datas where name=?";
                    PreparedStatement ps= con.prepareStatement(query);
                    ps.setString(1,user_name);
                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        System.out.println(" User deleted successfully!");
                    } else {
                        System.out.println(" No user found with that name.");
                    }
                    break;
                }
                case 5:{
                    System.out.println("exit");
                    con.close();
                    System.exit(11);
                }
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
