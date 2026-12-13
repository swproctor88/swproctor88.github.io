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



        if (contactId == null || contactId.length() > 10) {

            throw new IllegalArgumentException("Invalid contact ID");

        }



        this.contactId = contactId;



        // Use the setters to validate the remaining fields.

        setFirstName(firstName);

        setLastName(lastName);

        setPhone(phone);

        setAddress(address);

    }



    // Return the contact's unique ID.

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



    // Update the first name only when it meets the requirements.

    public void setFirstName(String firstName) {

        if (firstName == null || firstName.length() > 10) {

            throw new IllegalArgumentException("Invalid first name");

        }

        this.firstName = firstName;

    }



    // Update the last name only when it meets the requirements.

    public void setLastName(String lastName) {

        if (lastName == null || lastName.length() > 10) {

            throw new IllegalArgumentException("Invalid last name");

        }

        this.lastName = lastName;

    }



    // The phone number must contain exactly 10 digits.

    public void setPhone(String phone) {

        if (phone == null || !phone.matches("[0-9]{10}")) {

            throw new IllegalArgumentException("Invalid phone number");

        }

        this.phone = phone;

    }



    // The address is required and cannot exceed 30 characters.

    public void setAddress(String address) {

        if (address == null || address.length() > 30) {

            throw new IllegalArgumentException("Invalid address");

        }

        this.address = address;

    }

}