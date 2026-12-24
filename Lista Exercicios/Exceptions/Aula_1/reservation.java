import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class reservation {
   Integer roomNunber;
   Date checkIn;
   Date checkOut;

   public reservation(Integer roomNunber, Date checkIn, Date checkOut){
    this.roomNunber = roomNunber;
    this.checkIn = checkIn;
    this.checkOut = checkOut;
   }

   private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

   private long duration(){
    long diff = checkOut.getTime() - checkIn.getTime();
    return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
   }

   public void updateDates(Date checkIn, Date checkOut){
    Date now = new Date();
    if(checkIn.before(now) || checkOut.before(now)){
        throw new IllegalArgumentException("Reservation dates for update must be future dates");
    }
    if(!checkOut.after(checkIn)){
        throw new IllegalArgumentException("Check-out date must be after check-in date");
    }
    this.checkIn = checkIn;
    this.checkOut = checkOut;
   }


   public Integer getRoomNunber() {
    return roomNunber;
   }

   public void setRoomNunber(Integer roomNunber) {
    this.roomNunber = roomNunber;
   }

   public Date getCheckIn() {
    return checkIn;
   }


   public Date getCheckOut() {
    return checkOut;
   }

   @Override
   public String toString() {
    return "Room" + roomNunber + ", check-in: " + sdf.format(checkIn) + ", check-out: " + sdf.format(checkOut) + ", " + duration() + " nights"; 
   }

   

}
