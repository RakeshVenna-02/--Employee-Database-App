package org.example;

import org.example.Employee_database.DeletedataofEmployee;
import org.example.Employee_database.NewUserRegistration;
import org.example.Employee_database.UpdateEmployeeData;
import org.example.Employee_database.ViewAllData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final String url = "jdbc:mysql://localhost:3306/Employee_Database";
    private static final String Username = "root";
    private static final String password = "Rakesh9573@";

    public static void main(String[] args) {
        try {
            Connection connection = DriverManager.getConnection(url, Username, password);
            Scanner sc = new Scanner(System.in);
            while(true){
                System.out.println("Welcome to Employee_Database");
                System.out.println("1.Add User");
                System.out.println("2.Update Data");
                System.out.println("3.View Employee Data");
                System.out.println("4.Delete Employee Data");
                System.out.println("Enter You Input:");
                String input=sc.nextLine();

                switch (input){
                    case "1":
                        NewUserRegistration user=new NewUserRegistration(connection,sc);
                        user.Adduser();
                        break;
                    case "2":
                        UpdateEmployeeData update=new UpdateEmployeeData(connection,sc);
                        update.UpdateEmployeedetailsbyId();
                        break;
                    case "3":
                        ViewAllData viewdata=new ViewAllData(connection,sc);
                        viewdata.viewallUsers();
                        break;
                    case "4":
                        DeletedataofEmployee deletedata=new DeletedataofEmployee(connection,sc);
                        deletedata.deleteEmployeebyid();
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        return;
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
