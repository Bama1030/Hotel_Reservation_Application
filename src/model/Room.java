package model;

public class Room implements IRoom{

    private final String roomNumber;
    private final  double price;
    private final RoomType roomType;

    public Room(String roomNumber, double price, RoomType roomType) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.roomType = roomType;
    }


    @Override
    public String getRoomNumber() {
        return roomNumber;
    }

    @Override
    public Double getRoomPrice() {
        return 0.0;
    }

    @Override
    public RoomType getRoomType() {
        return null;
    }

    @Override
    public boolean isFree() {
        return false;
    }

    @Override
    public String toString(){
        return "RoomNumber: "+roomNumber+", RoomType: "+roomType+", Price: "+(isFree()?"free":price);
    }
}
