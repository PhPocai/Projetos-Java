import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        try{
            System.out.println("Room number: ");
            int roomNumber = sc.nextInt();
            System.out.println("Check-in date (dd/MM/yyyy): ");
            Date checkIn = (Date) sdf.parse(sc.next());
            System.out.println("Check-out date (dd/MM/yyyy): ");
            Date checkOut = (Date) sdf.parse(sc.next());

            reservation reservation = new reservation(roomNumber, checkIn, checkOut);

            System.out.println("Reservation: " + reservation);
            System.out.println();
            System.out.println("Enter data to update the reservation: ");
            System.out.println("New check-in date (dd/MM/yyyy): ");
            Date newCheckIn = (Date) sdf.parse(sc.next());
            System.out.println("New check-out date (dd/MM/yyyy): ");
            Date newCheckOut = (Date) sdf.parse(sc.next());

            reservation.updateDates(newCheckIn, newCheckOut);
            System.out.println("Reservation: " + reservation);

            sc.close();
        } catch (ParseException e) {
               System.out.println("Invalid date format");
        } 
}
}