public class Delivery {
    private String address;
    private String recipientName;
    private String contactNumber;

    public Delivery(String address, String recipientName, String contactNumber) {
        this.address = address;
        this.recipientName = recipientName;
        this.contactNumber = contactNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public String getContactNumber() {
        return contactNumber;
    }
}