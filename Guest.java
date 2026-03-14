public class Guest {
    private String id;
    private String name;
    private String phone;

    public Guest(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void displayGuest() {
        System.out.println("Guest ID: " + id + ", Name: " + name + ", Phone: " + phone);
    }
}
