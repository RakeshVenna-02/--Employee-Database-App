package org.example.Employee_database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeletedataofEmployee {
    private Connection connection;
    private Scanner scanner;
    private int id;
    public DeletedataofEmployee(Connection connection,Scanner scanner){
        this.connection = connection;
        this.scanner=scanner;
    }
    public  void deleteEmployeebyid(){
        System.out.println("Enter Employee_id to delete:");
        int id=scanner.nextInt();
        scanner.nextLine();
        String Query="DELETE FROM Personal_data WHERE id= ?";
       try( PreparedStatement preparedStatement=connection.prepareStatement(Query)){
               preparedStatement.setInt(1,id);
               int affectedrows=preparedStatement.executeUpdate();
           if (affectedrows > 0) {
               System.out.println("Employee with ID " + id + " deleted successfully.");
           } else {
               System.out.println("No employee found with ID " + id);
           }
       }catch (Exception e){
           System.out.println(e.getMessage());
       }
    }
}
