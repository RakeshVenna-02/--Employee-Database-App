package org.example.Employee_database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UpdateEmployeeData {
    private  Connection connection ;
    private  Scanner scanner;
    private int id;
    public UpdateEmployeeData(Connection connection,Scanner scanner){
        this.connection=connection;
        this.scanner=scanner;

    }
    public void UpdateEmployeedetailsbyId() {
        System.out.println("Enter employee_id to update:");
        int id = scanner.nextInt();
        System.out.println("Which field do you want to update?");
        System.out.println("1. First Name\n2. Last Name\n3. Email\n4. Gender\n5. Department\n6. Contact Number");
        int choice = scanner.nextInt();
        String column_name;
        switch (choice) {
            case 1: column_name = "first_name"; break;
            case 2: column_name = "last_name"; break;
            case 3: column_name = "email_address"; break;
            case 4: column_name = "gender"; break;
            case 5: column_name = "department"; break;
            case 6: column_name = "contact_number"; break;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        System.out.println("Enter new value:");
        scanner.nextLine();
        String newValue = scanner.nextLine();

        String query = "UPDATE Personal_data SET " + column_name + " = ? WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            if (choice == 6) {
                // contact_number is numeric
                preparedStatement.setLong(1, Long.parseLong(newValue));
            } else {
                preparedStatement.setString(1, newValue);
            }
            preparedStatement.setInt(2, id);

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("✅ Updated Employee data successfully.");
            } else {
                System.out.println("❌ No record found with that ID.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}


