package model;

import exception.InvalidInputException;
import interfaces.Contactable;

public class Owner extends ClinicPerson implements Contactable {
    private String phone;
    private String address;

    public Owner(int ownerId, String fullName, String phone, String address) {
        super(ownerId, fullName);
        setPhone(phone);
        setAddress(address);
    }

    @Override
    public String getRole() {
        return "OWNER";
    }

    @Override
    public void introduce() {
        System.out.println("Owner: " + fullName + " (" + getContactInfo() + ")");
    }

    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new InvalidInputException("Phone cannot be empty");
        }
        this.phone = phone.trim();
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new InvalidInputException("Address cannot be empty");
        }
        this.address = address.trim();
    }

    @Override
    public String getContactInfo() {
        return "phone=" + phone + ", address=" + address;
    }

    @Override
    public String toString() {
        return "Owner{id=" + id + ", fullName='" + fullName + "', phone='" + phone + "', address='" + address + "'}";
    }
}
