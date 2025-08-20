package commandline;

import api.HotelResource;
import model.Customer;
import model.IRoom;
import model.Reservation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class MainMenu {
    private  static  final Scanner sc= new Scanner(System.in);
    private  static final SimpleDateFormat SDF= new SimpleDateFormat("dd/MM/yy");
    private static final HotelResource hotelResource = HotelResource.getInstance();


    static {SDF.setLenient(false);}

    public  static  void start(){
        boolean exit= false;
        while(!exit){
            printMenu();
            String choice= sc.nextLine().trim();
            switch (choice){
                case "1" -> findAndReserve();
                case "2"-> seeReservations();
                case "3"-> createAccount();
                case "4"-> AdminMenu.getInstance().start();
                case "5" -> {
                    System.out.println("Exit");
                    exit= true;
                }
                default -> System.out.println("Invalid option. Please enter between 1-5.");
            }
        }
    }

    private  static void printMenu(){
        System.out.println("\n .... Main Menu ....");
        System.out.println("1. Find and Reserve a room");
        System.out.println("2. See my reservations");
        System.out.println("3. Create an Account");
        System.out.println("4. Admin -- Open the admin menu");
        System.out.println("5. Exit");
        System.out.println(" select between 1-5");
    }

    private static void findAndReserve(){
        try{
            Date checkIn = readDate("Enter check-in date (dd/MM/yy): ");
            Date checkOut = readDate("Enter check-out date (dd/MM/yy): ");

            if (!checkOut.after(checkIn)){
                System.out.println("Check out must be after check in");
                return;
            }


            Collection<IRoom> available = hotelResource.findARoom(checkIn,checkOut);
            if (available.isEmpty()){
                System.out.println("No rooms available for chosen dates.");

                Collection<IRoom>recommended= hotelResource.findRecommendedRoom(checkIn,checkOut);
                if(recommended.isEmpty()){
                    System.out.println("No recommended rooms available.");
                    return;
                }
                Date newCheckIn= addDays(checkIn,7);
                Date newCheckOut= addDays(checkOut,7);

                System.out.println("Recommended rooms available if you shift your stay by 7 days: ");
                recommended.forEach(System.out::println);
                System.out.println("Suggested CheckIn: "+SDF.format(newCheckIn));
                System.out.println("Suggested CheckOut: "+SDF.format(newCheckOut));

                checkIn= newCheckIn;
                checkOut= newCheckOut;
                available= recommended;
            }
            System.out.println("Available rooms:");
            available.forEach(System.out::println);

            System.out.print("Book a room? (y/n): ");
            if (!sc.nextLine().trim().equalsIgnoreCase("y")){
                return;
            }
            System.out.print("Enter your email: ");
            String email=sc.nextLine().trim();
            Customer c= hotelResource.getCustomer(email);
            if (c==null){
                System.out.println("No Account. Please create one first.");
                return;
            }

            System.out.print("Enter room number to book: ");
            String roomNo= sc.nextLine().trim();
            IRoom room= hotelResource.getRoom(roomNo);
            if (room==null){
                System.out.println("Invalid room number.");
                return;
            }

            Reservation res=hotelResource.bookARoom(email,room,checkIn,checkOut);
            System.out.println("Booked: "+res);
        }catch (ParseException e){
            System.out.println("Invalid date format. use dd/MM/yyyy.");
        } catch (Exception e) {
            System.out.println("Booking error: "+e.getMessage());
        }
    }

    private static Date addDays(Date date, int days) {
        Calendar cal= Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DATE,days);
        return cal.getTime();
    }

    private static void seeReservations(){
        System.out.print("Enter your Email: ");
        String email=sc.nextLine().trim();
        Collection<Reservation> reservations =hotelResource.getCustomersReservations(email);
        if (reservations ==null || reservations.isEmpty()){
            System.out.println("No Reservations. ");
        }else {
            reservations.forEach(System.out::println);
        }
    }

    private static void createAccount(){
        System.out.print("Email: ");
        String email= sc.nextLine().trim();
        System.out.print("First Name: ");
        String first= sc.nextLine().trim();
        System.out.print("Last Name: ");
        String last= sc.nextLine().trim();
        hotelResource.createACustomer(email,first,last);
        System.out.println("Account Created: "+email);
    }

    private static Date readDate(String p) throws  ParseException{
        System.out.print(p);
        return SDF.parse(sc.nextLine().trim());
    }
}
