package api;

import model.Customer;
import model.IRoom;
import model.Reservation;
import service.CustomerService;
import service.ReservationService;

import java.util.*;

public class HotelResource {

    private final CustomerService customerService= CustomerService.getInstance();
    private final ReservationService reservationService= ReservationService.getInstance();

    private static HotelResource INSTANCE;
    private HotelResource(){ }
    public static  HotelResource getInstance(){
        if(INSTANCE == null) {
            INSTANCE = new HotelResource();

        }
        return  INSTANCE;
    }

    public Customer getCustomer(String email){
        return customerService.getCustomer(email);
    }

    public  void createACustomer(String email, String firstName,String lastName){
        customerService.addCustomer(email,firstName,lastName);
    }

    public IRoom getRoom(String roomNumber){
        return reservationService.getARoom(roomNumber);
    }

    public Reservation bookARoom(String customerEmail,IRoom room,Date checkInDate,Date checkOutDate){
        Customer customer=customerService.getCustomer(customerEmail);
        if (customer==null){
            throw new IllegalArgumentException("Customer not found with this email: "+customerEmail);
        }
        return  reservationService.reserveARoom(customer,room,checkInDate,checkOutDate);
    }

    public Collection<Reservation>getCustomersReservations(String customerEmail){
        Customer customer=customerService.getCustomer(customerEmail);
        if (customer== null){
            return Collections.emptyList();
        }
        return reservationService.getCustomersReservation(customer);
    }

    public Collection<IRoom> findARoom(Date checkIn, Date checkOut){
        return reservationService.findRooms(checkIn,checkOut);
    }

    public Collection<IRoom> findRecommendedRoom(Date checkIn,Date checkOut){
        return reservationService.findRecommendedRoom(checkIn,checkOut);
    }

}
