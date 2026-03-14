public class Room {
    private String roomNumber;
    private String status; // "premium" or "normal"
    private boolean available;

    public Room(String roomNumber, String status, boolean available) {
        this.roomNumber = roomNumber;
        this.status = status.toLowerCase();
        this.available = available;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getStatus() {
        return status;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayRoom() {
        System.out.println("Room No: " + roomNumber + " | Status: " + status + " | Available: " + (available ? "Yes" : "No"));
    }
}
