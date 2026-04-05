package HospitalMangementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class patient {
    private Connection connection;
    private Scanner scanner;

    public patient(Connection connection,Scanner scanner)
    {
        this.connection = connection;
        this.scanner = scanner;

    }
    public void addPatient()
    {
        System.out.print("Enter Patient Name: ");
        String name = scanner.next();
        System.out.print("Enter patient Age:");
        int age = scanner.nextInt();
        System.out.print("Enter patient Gender:");
        String gender = scanner.next();

        try{
            String query = "INSERT INTO patients(name, age, gender) VALUES (?, ?, ?)";
            PreparedStatement preparedstatement = connection.prepareStatement(query);
            preparedstatement.setString(1, name);
            preparedstatement.setInt(2, age);
            preparedstatement.setString(3, gender);
            int affectedRows = preparedstatement.executeUpdate();
            if(affectedRows>0)
            {
                System.out.println("patient added sucessfully");
            }else{
                System.out.println("Failed to added patient!!");
            }


        }catch(SQLException e)
        {
        e.printStackTrace();
        }
    }

    public void viewPatients()
    {
      String query = "select * from patients";
      try{
          PreparedStatement preparedStatement= connection.prepareStatement(query);
          ResultSet resultSet = preparedStatement.executeQuery();
          System.out.println("+------------+-----------------+--------+-----------+");
          System.out.println("| patient ID | Name             |Age     |Gender     |");
          System.out.println("+------------+-----------------+--------+-----------+");
          while ((resultSet.next())){
              int id = resultSet.getInt("id");
              String name = resultSet.getString("name");
              int age = resultSet.getInt("age");
              String gender =resultSet.getString("gender");
              System.out.printf("|%-12s|%-20s|%-7s|%-10s|\n,id,name,age,gender");
              System.out.println("+------------+-----------------+--------+-----------+");

          }

      } catch (SQLException e){
          e.printStackTrace();
      }
    }
    public boolean getPatientById(int id){
        String query = "select * from patients where id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return  true;
            }else{
                return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

}
