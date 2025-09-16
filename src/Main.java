import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/car_rental";
        String user = "root";
        String password = "";

        try {
            //connection
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database!");

            //statement
            Statement statement = connection.createStatement();

            //Execute query
            String query = "SELECT * FROM cars";
            ResultSet rs = statement.executeQuery(query);

            //Display results from query
            System.out.println("Car List:");
            System.out.println("ID | Brand | Model | Fuel | License | First Reg | Odometer | Category");
            while (rs.next()) {
                int id = rs.getInt("car_id");
                String brand = rs.getString("brand");
                String model = rs.getString("model");
                String fuel = rs.getString("fuel_type");
                String license = rs.getString("license_plate");
                String firstReg = rs.getString("first_reg");
                int odometer = rs.getInt("odometer");
                String category = rs.getString("category");

                System.out.printf("%d | %s | %s | %s | %s | %s | %d | %s%n",
                        id, brand, model, fuel, license, firstReg, odometer, category);
            }
            Scanner scanner = new Scanner(System.in);

            boolean running = true;

            System.out.println(" ");

            //user types the number of the car he wants to rent

            System.out.println("write the car id of the car you want to rent");

            int carChoice = Integer.parseInt(scanner.nextLine());

            //car is deleted from from database. (Should be moved to new table for rented cars)
            String querytwo = "DELETE FROM cars WHERE car_id = " + carChoice;
            int rowsDeleted = statement.executeUpdate(querytwo);

            //system prompts user for information
            System.out.println("Please enter your Name");

            String customerName = scanner.nextLine();

            System.out.println("Please enter your phonenumber");

            int customerPhone = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Please enter your Email");

            String customerEmail = scanner.nextLine();

            // user information is stored in the customer_information table in the database
            String queryThree = "INSERT INTO customer_information (name, mobile, email) VALUES ('"
                    + customerName + "', " + customerPhone + ", '" + customerEmail + "')";
            statement.executeUpdate(queryThree);

            System.out.println("Congratulations, your information has been registered and, and your car is ready to be picked up!");

            rs.close();
            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
