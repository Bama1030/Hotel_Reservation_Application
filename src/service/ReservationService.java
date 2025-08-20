package service;

import model.Customer;
import model.IRoom;
import model.Reservation;

import java.util.*;


public class ReservationService {

    private static ReservationService INSTANCE;
    private static final int RECOMENDATE_OFFSET_DAYS = 7;
    private final HashMap<String, IRoom> rooms = new HashMap<>();
    private final Set<Reservation> reservations= new HashSet<>();

    private ReservationService(){}

    public  static ReservationService getInstance(){
        if(INSTANCE == null){
            INSTANCE =new ReservationService();
        }
        return INSTANCE;
    }

    public  void addRoom(IRoom room){
        rooms.put(room.getRoomNumber(),room);
        System.out.println("Add Room: "+ room.getRoomNumber());
        System.out.println("Current Room: "+rooms.keySet());
    }

    public  IRoom getARoom(String roomId){
        System.out.println("Available Rooms are: "+ rooms.keySet());
        return  rooms.get(roomId);

    }


    public Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate){
        for(Reservation r : reservations){
            if (r.getRoom().getRoomNumber().equals(room.getRoomNumber()) && dateOverlap(r.getCheckInDate(),r.getCheckOutDate(),checkInDate,checkOutDate)){
                throw  new IllegalArgumentException("Room is Already booked for these dates.");
            }
        }
        Reservation newReservation = new Reservation(customer,room, checkInDate, checkOutDate);
        reservations.add(newReservation);
        return newReservation;
    }

    private boolean dateOverlap(Date start1, Date end1, Date start2, Date end2) {
        return start1.before(end2) && start2.before(end1);
    }


    public  Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate){
        List<IRoom> available= new ArrayList<>();
        for(IRoom room: rooms.values()){
            boolean isAvailable = true;
            for(Reservation r: reservations){
                if(r.getRoom().getRoomNumber().equals(room.getRoomNumber()) && dateOverlap(r.getCheckInDate(),r.getCheckOutDate(),checkInDate,checkOutDate)){
                    isAvailable= false;
                    break;
                }
            }
            if(isAvailable){
                available.add(room);
            }
        }
        return  available;
    }

    public Collection<IRoom> findRecommendedRoom(Date checkInDate,Date checkOutDate){
        Date newCheckIn = addDays(checkInDate,RECOMENDATE_OFFSET_DAYS);
        Date newCheckOut = addDays(checkOutDate,RECOMENDATE_OFFSET_DAYS);

        return findRooms(newCheckIn,newCheckOut);
    }


    public Collection<Reservation> getCustomersReservation(Customer customer){
        List<Reservation> result =new ArrayList<>();
        for(Reservation r:reservations){
            if(r.getCustomer().equals(customer)){
                result.add(r);
            }
        }
        return  result;
    }

    public  void printAllReservation(){
        if (reservations.isEmpty()){
            System.out.println("No Reservations are found.");
        }else {
            reservations.forEach(System.out::println);
        }
    }


    public Collection<IRoom> getAllRooms(){
        return  rooms.values();
    }

    private  Date addDays(Date date, int days){
        Calendar cal= Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DATE,days);
        return cal.getTime();
    }


}
