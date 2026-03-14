import java.util.List;

public class Bill {
    private String guestId;
    private List<Reservation> reservations;

    public Bill(String guestId, List<Reservation> reservations) {
        this.guestId = guestId;
        this.reservations = reservations;
    }

    public void generateBill() {
        double total = 0;
        System.out.println("------ Bill for Guest ID: " + guestId + " ------");

        for (Reservation res : reservations) {
            double charge = res.calculateCharge();
            total += charge;
            System.out.println(res.getType() + " (" + res.getStatus() + "): " + charge);
        }

        System.out.println("----------------------------------");
        System.out.println("Total Amount: " + total);
    }
}
