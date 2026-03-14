public class ServiceReservation extends Reservation {

    public ServiceReservation(String guestId, String status) {
        super(guestId, status);
    }

    @Override
    public double calculateCharge() {
        return status.equals("premium") ? 3500 : 2000;
    }

    @Override
    public String getType() {
        return "Service";
    }
}
