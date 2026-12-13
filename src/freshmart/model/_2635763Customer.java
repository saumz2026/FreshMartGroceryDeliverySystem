
package freshmart.model;

public class _2635763Customer {

    private int customerId;
    private String nic;
    private String fullName;
    private String contactNumber;
    private String deliveryAddress;
    private String email;

    public _2635763Customer(int customerId, String nic,
            String fullName, String contactNumber,
            String deliveryAddress, String email) {

        this.customerId = customerId;
        this.nic = nic;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.deliveryAddress = deliveryAddress;
        this.email = email;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getNic() {
        return nic;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getEmail() {
        return email;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    @Override
public String toString() {
    return fullName + " - " + nic;
}
}
