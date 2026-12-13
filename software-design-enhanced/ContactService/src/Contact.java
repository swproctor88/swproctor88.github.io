public class Contact {

    // The contact ID cannot be changed after the contact is created.
    private final String contactId;

    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    // Create a contact and validate all required fields.
    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {

        ContactValidator.validateContactId(contactId);

        this.contactId = contactId;

        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFirstName(String firstName) {
        ContactValidator.validateFirstName(firstName);
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        ContactValidator.validateLastName(lastName);
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        ContactValidator.validatePhone(phone);
        this.phone = phone;
    }

    public void setAddress(String address) {
        ContactValidator.validateAddress(address);
        this.address = address;
    }
}