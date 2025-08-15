package org.example.Employee_database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Period;
import java.util.Scanner;

public class NewUserRegistration {
    private Connection connection;
    private Scanner scanner;

    public NewUserRegistration(Connection connection,Scanner scanner){
        this.connection=connection;
        this.scanner=scanner;

    }public void Adduser(){
       try{
           System.out.println("Enter your first_name:");
           String first_name=scanner.nextLine();
           System.out.println("Enter your last_name:");
           String last_name=scanner.nextLine();
           System.out.println("Enter valid email_id");
           String email_id=scanner.nextLine();
           System.out.println("Enter Your Gender");
           String gender=scanner.nextLine();
           System.out.println("Enter Your Department");
           String department=scanner.nextLine();
           System.out.println("Enter Your contact_number");
           String contact_number=scanner.next();
           if(emailExists(email_id)){
               System.out.println("⚠️ Email already registered. Try logging in");
               return;
           }
           String Query="Insert into Personal_data (first_name,last_name,email_address,gender,department,contact_number) VALUES(?,?,?,?,?,?)";
           PreparedStatement preparedStatement=connection.prepareStatement(Query);
           preparedStatement.setString(1,first_name);
           preparedStatement.setString(2,last_name);
           preparedStatement.setString(3,email_id);
           preparedStatement.setString(4,gender);
           preparedStatement.setString(5,department);
           preparedStatement.setString(6,contact_number);
           int affected_rows=preparedStatement.executeUpdate();
           if(affected_rows>0){
               System.out.println("✅ User added successfully.");
           } else {
               System.out.println("❌ Failed to add user.");
           }
       }catch (Exception e){
           System.out.println(e.getMessage());
       }
    }
    public boolean emailExists(String email_address){
        String Query = "Select 1 from Personal_data where email_address= ? ";
        try (PreparedStatement preparedStatement = connection.prepareStatement(Query)){
            preparedStatement.setString(1,email_address);
            ResultSet resultSet=preparedStatement.executeQuery();
            return resultSet.next();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }
}
