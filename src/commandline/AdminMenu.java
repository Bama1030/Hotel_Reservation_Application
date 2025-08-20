package commandline;

import api.AdminResource;
import model.Customer;
import model.IRoom;
import model.Room;
import model.RoomType;

import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class AdminMenu {
    private static final AdminMenu instance =new AdminMenu();
    private static final Scanner sc= new Scanner(System.in);
    private static final AdminResource adminResource= AdminResource.getInstance();

    private AdminMenu(){ }
    public  static AdminMenu getInstance(){
        return instance;
    }

    public void start(){
        boolean back= false;
        while (!back){
            printMenu();
            String opt=sc.nextLine().trim();
            switch (opt){
                case "1"-> showAllCustomers();
                case "2"-> showAllRooms();
                case "3"-> adminResource.displayAllReservations();
                case "4"-> addRoom();
                case "5"-> back=true;
                default -> System.out.println("Invalid option. Please enter 1-5.");
            }
        }
    }

    private void printMenu(){
        System.out.println("\n ....Admin Menu....");
        System.out.println("1. See All Customers");
        System.out.println("2. See All Rooms");
        System.out.println("3. See All Reservations");
        System.out.println("4. Add a Room");
        System.out.println("5. Back to Main menu");
        System.out.print("Select option 1-5: ");
    }

    private void showAllCustomers(){
        Collection<Customer> customers= adminResource.getAllCustomers();
        if (customers==null || customers.isEmpty()){
            System.out.println("No Customers present.");
        }else {
            customers.forEach(System.out::println);
        }
    }

    private void showAllRooms(){
        Collection<IRoom> rooms= adminResource.getAllRooms();
        if (rooms == null || rooms.isEmpty()){
            System.out.println("No Rooms present.");
        }else {
            rooms.forEach(System.out::println);
        }
    }

    private void addRoom(){
        try{
            System.out.print("Room Number: ");
            String number= sc.nextLine().trim();

            System.out.print("Price: ");
            double price=Double.parseDouble(sc.nextLine().trim());

            System.out.print("Room Type (SINGLE/DOUBLE): ");
            String typeInput= sc.nextLine().trim().toUpperCase();
            RoomType type=RoomType.valueOf(typeInput);

            IRoom room= new Room(number,price,type);
            adminResource.addRoom(List.of(room));
            System.out.println("Room Added: "+room);
        }catch (NumberFormatException e){
            System.out.println("Invalid Price. Room not added.");
        }catch (IllegalArgumentException e){
            System.out.println("Invalid room type. use SINGLE or DOUBLE.");
        }
    }
}
