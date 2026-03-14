public abstract class Reservation implements Billable {
    protected String guestId;
    protected String status; // "premium" or "normal"

    public Reservation(String guestId, String status) {
        this.guestId = guestId;
        this.status = status.toLowerCase();
    }

    public String getGuestId() {
        return guestId;
    }

    public String getStatus() {
        return status;
    }

    public abstract String getType(); // Room or Service
}
