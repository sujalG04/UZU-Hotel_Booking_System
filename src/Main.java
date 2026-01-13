import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.InputMismatchException;
public class Main {
    private static final String url = "jdbc:mysql://localhost:3306/hotel";
    private static final String username = "root";
    private static final String password = "mysql@123";
    public static void main(String[] args)  {
       try{
           Scanner sc = new Scanner(System.in);
           Connection con = DriverManager.getConnection(url , username , password);

           while(true){
               System.out.println("----------------------------");
               System.out.println("| HOTEL RESERVATION SYSTEM |");
               System.out.println("| 1. Reserve a room        |");
               System.out.println("| 2. View Reservation      |");
               System.out.println("| 3. Get Room number       |");
               System.out.println("| 4. Update Reservation    |");
               System.out.println("| 5. Delete Reservation    |");
               System.out.println("| 0. Exit                  |");
               System.out.println("----------------------------");
               System.out.print("select an option : ");
               int userChoice = sc.nextInt();
               if(userChoice == 0){
                   System.out.println("-------------------------------------------------------");
                   System.out.print("|                 Exiting");
                   exit();
                   System.out.println("                        |");
                   System.out.println("|    Thank you for visiting Reservation System ^_~    |");
                   System.out.println("-------------------------------------------------------");
                   break;
               }
               switch (userChoice){
                   case 1:
                       reserve(con , sc);
                       break;
                   case 2:
                       showReservation(con );
                       break;
                   case 3:
                       getRoomNo(con , sc);
                       break;
                   case 4:
                       updateReservation(con , sc);
                       break;
                   case 5:
                       deleteReservation(sc ,con);
                       break;
                   default:
                       System.out.println("-------------------------------------------------------");
                       System.out.println("|                 Invalid Input !                     |");
                       System.out.println("-------------------------------------------------------");
               }
           }
       }
       catch(InputMismatchException e){
           System.out.println("-------------------------------------------------------");
           System.out.println("|  "+ e.getMessage()+ "    |");
           System.out.println("-------------------------------------------------------");       }
       catch(SQLException e){
           System.out.println("-------------------------------------------------------");
           System.out.println("|  "+ e.getMessage()+ "    |");
           System.out.println("-------------------------------------------------------");       }

    }

    private static void reserve(Connection con, Scanner sc){
        System.out.print("Enter Guest Name : ");
        sc.nextLine(); // used to contain \n value ; if remove then inside name it will store \n
        String name = sc.nextLine();
        System.out.print("Select room number : ");
        int room_no = Integer.parseInt(sc.next());

        System.out.print("Enter contact number : ");
        long contact_no = sc.nextLong();
        String query =
                "INSERT INTO reservation(name , room_no , contact_no) VALUES( ? ,? , ?);";
        try{
            PreparedStatement prestmt = con.prepareStatement(query);
            prestmt.setString(1 , name);
            prestmt.setInt(2 , room_no);
            prestmt.setLong(3, contact_no);
            int rowAffected = prestmt.executeUpdate();
            if(rowAffected > 0){
                System.out.println("-------------------------------------------------------");
                System.out.println("|               Hotel Booking Successfull !           |");
                System.out.println("-------------------------------------------------------");
            }
            else{
                System.out.println("-------------------------------------------------------");
                System.out.println("|              Hotel Booking Failed !                 |");
                System.out.println("-------------------------------------------------------");
            }
        }
        catch(SQLException e){
            System.out.println("-------------------------------------------------------");
            System.out.println("|  "+ e.getMessage()+ "    |");
            System.out.println("-------------------------------------------------------");        }

    }


    private static void showReservation(Connection con) {
        String query = "SELECT * FROM reservation;";

        try {
            PreparedStatement prestmt = con.prepareStatement(query);
            ResultSet rs = prestmt.executeQuery();
            System.out.println("+-----+----------------------+--------+-------------+-----------------------+");
            System.out.println("| ID  | Guest Name           | Room No| Contact No  | Reservation Date      |");
            System.out.println("+-----+----------------------+--------+-------------+-----------------------+");


            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int room_no = rs.getInt("room_no");
                long contact_no = rs.getLong("contact_no");
                String date = rs.getTimestamp("reservation_date").toString();
                System.out.printf("| %-3d | %-20s | %-6d | %-11d | %-20s |\n",id,name,room_no,contact_no,date);
                System.out.println("+-----+----------------------+--------+-------------+-----------------------+");


            }
        } catch (SQLException e) {
            System.out.println("-------------------------------------------------------");
            System.out.println("| "+e.getMessage()+" |");
            System.out.println("-------------------------------------------------------");

        }
    }


    private static void deleteReservation(Scanner sc ,Connection con){
        System.out.print("Enter Reservation ID To Delete : ");
       int id = sc.nextInt();
        String query ="DELETE FROM reservation WHERE id = ?;";

        try{
            PreparedStatement prestmt = con.prepareStatement(query);
            prestmt.setInt(1, id);
            int rowAffected = prestmt.executeUpdate();
            if(rowAffected > 0){
                System.out.println("-------------------------------------------------------");
                System.out.println("|      Hotel Reservation Deleted Successfully !       |");
                System.out.println("-------------------------------------------------------");
            }
            else{
                System.out.println("-------------------------------------------------------");
                System.out.println("|        Hotel Reservation Deletion Failed !          |");
                System.out.println("-------------------------------------------------------");
            }
        }
        catch(SQLException e){
            System.out.println("-------------------------------------------------------");
            System.out.println("|  "+ e.getMessage()+ "    |");
            System.out.println("-------------------------------------------------------");

        }

    }

    private static void updateReservation(Connection con, Scanner sc){
        System.out.print("Enter Reservation ID For Update : ");
        int id = sc.nextInt();
        System.out.print("Enter Updated Name : ");
        sc.nextLine();
        String name = sc.nextLine();
        System.out.print("Enter Updated Room Number : ");
        int room_no = sc.nextInt();
        System.out.print("Enter Updated Contact Number : ");
        long contact_no = sc.nextLong();
        String query ="UPDATE reservation SET name = ?, room_no= ? , contact_no= ?, reservation_date=CURRENT_TIMESTAMP WHERE id=?;";

        try{
            PreparedStatement prestmt = con.prepareStatement(query);
            prestmt.setString(1, name);
            prestmt.setInt(2, room_no);
            prestmt.setLong(3 , contact_no);
            prestmt.setInt(4 , id);
            int rowAffected = prestmt.executeUpdate();
            if(rowAffected > 0){
                System.out.println("-------------------------------------------------------");
                System.out.println("|      Hotel Reservation Updated Successfully !       |");
                System.out.println("-------------------------------------------------------");
            }
            else{
                System.out.println("-------------------------------------------------------");
                System.out.println("|        Hotel Reservation Update Failed !            |");
                System.out.println("-------------------------------------------------------");
            }
        }
        catch(SQLException e){
            System.out.println("-------------------------------------------------------");
            System.out.println("|  "+ e.getMessage()+ "    |");
            System.out.println("-------------------------------------------------------");
        }

    }


    private static void getRoomNo(Connection con, Scanner sc) {
        System.out.print("Enter Reservation ID : ");
        int id = sc.nextInt();
        String query = "SELECT name ,room_no FROM reservation WHERE id= ?;"; // spaceholder ?

        try {
            PreparedStatement prestmt = con.prepareStatement(query);
            prestmt.setInt(1, id);
            ResultSet rs = prestmt.executeQuery();
            rs.next();
            String name = rs.getString("name");
            int room_no = rs.getInt("room_no");
            System.out.println("-------------------------------------------------------");
            System.out.printf("|        %-17s Room Number : %-10d   |\n",name , room_no);
            System.out.println("-------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("-------------------------------------------------------");
            System.out.println("|  Reservation ID does not exist yet ! Try Again...   |");
            System.out.println("|  "+ e.getMessage()+ "             |");
            System.out.println("-------------------------------------------------------");        }
    }


     private static void exit(){
        int i = 5;
        while(i > 0){
            System.out.print(".");
            try{
                Thread.sleep(500);
            }
            catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
            i--;
        }
     }

}