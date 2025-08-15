package org.example.Employee_database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ViewAllData {
    private Connection connection;
    private Scanner scanner;
    public ViewAllData(Connection connection,Scanner scanner){
        this.connection=connection;
        this.scanner=scanner;
    }

    public  void viewallUsers(){
        String Query="Select * from Personal_data";
        try(PreparedStatement preparedStatement=connection.prepareStatement(Query)){
            ResultSet resultSet=preparedStatement.executeQuery();
            while (resultSet.next()){
               int id=resultSet.getInt("id");
               String first_name=resultSet.getString("first_name");
               String last_name=resultSet.getString("last_name");
               String email_address=resultSet.getString("email_address");
               String gender=resultSet.getString("gender");
               String department=resultSet.getString("department");
               long contact_number=resultSet.getLong("contact_number");
                System.out.println(id + " | " + first_name + " | " + last_name + " | " + email_address + " | " + gender + " | " + department + " | " + contact_number);
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
