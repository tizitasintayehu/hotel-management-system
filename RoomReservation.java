public class RoomReservation extends Reservation {
    private String roomNumber;

    public RoomReservation(String guestId, String status, String roomNumber) {
        super(guestId, status);
        this.roomNumber = roomNumber;
    }

    @Override
    public double calculateCharge() {
        return status.equals("premium") ? 700 : 400;
    }

    @Override
    public String getType() {
        return "Room";
    }

    public String getRoomNumber() {
        return roomNumber;
    }
}
