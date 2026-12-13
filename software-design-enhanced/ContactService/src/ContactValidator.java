public class ContactValidator {

    private ContactValidator() {
        // Prevent this utility class from being created.
    }

    public static void validateContactId(String contactId) {
        if (contactId == null || contactId.isBlank() || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
        }
    }

    public static void validateFirstName(String firstName) {
        if (firstName == null || firstName.isBlank() || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }
    }

    public static void validateLastName(String lastName) {
        if (lastName == null || lastName.isBlank() || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }
    }

    public static void validatePhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }

    public static void validateAddress(String address) {
        if (address == null || address.isBlank() || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }
    }
}