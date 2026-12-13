import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ContactTest {

    // Confirm that a valid contact stores and returns all five fields.
    @Test
    void testCreateValidContact() {
        Contact contact = new Contact(
                "12345", "Steven", "Proctor",
                "1234567890", "123 Main Street");

        assertEquals("12345", contact.getContactId());
        assertEquals("Steven", contact.getFirstName());
        assertEquals("Proctor", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    // Confirm that values at the maximum allowed lengths are accepted.
    @Test
    void testMaximumAllowedLengths() {
        Contact contact = new Contact(
                "1234567890",
                "1234567890",
                "ABCDEFGHIJ",
                "0123456789",
                "123456789012345678901234567890");

        assertEquals(10, contact.getContactId().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(30, contact.getAddress().length());
    }

    // Contact IDs are required, cannot be blank, and cannot exceed 10 characters.
    @Test
    void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(null, "Steven", "Proctor",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("", "Steven", "Proctor",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("   ", "Steven", "Proctor",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345678901", "Steven", "Proctor",
                        "1234567890", "123 Main Street"));
    }

    // First names are required, cannot be blank, and cannot exceed 10 characters.
    @Test
    void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", null, "Proctor",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "", "Proctor",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "   ", "Proctor",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "12345678901", "Proctor",
                        "1234567890", "123 Main Street"));
    }

    // Last names are required, cannot be blank, and cannot exceed 10 characters.
    @Test
    void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", null,
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "   ",
                        "1234567890", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "12345678901",
                        "1234567890", "123 Main Street"));
    }

    // Phone numbers must contain exactly 10 numerical digits.
    @Test
    void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        null, "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        "", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        "123456789", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        "12345678901", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        "12345abcde", "123 Main Street"));
    }

    // Addresses are required, cannot be blank, and cannot exceed 30 characters.
    @Test
    void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        "1234567890", null));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        "1234567890", ""));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        "1234567890", "   "));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345", "Steven", "Proctor",
                        "1234567890",
                        "1234567890123456789012345678901"));
    }

    // Confirm that all four permitted fields can be updated.
    @Test
    void testUpdateContactFields() {
        Contact contact = new Contact(
                "12345", "Steven", "Proctor",
                "1234567890", "Old Address");

        contact.setFirstName("John");
        contact.setLastName("Smith");
        contact.setPhone("0987654321");
        contact.setAddress("New Address");

        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("New Address", contact.getAddress());
    }

    // Updating other fields must not change the contact ID.
    @Test
    void testContactIdDoesNotChange() {
        Contact contact = new Contact(
                "12345", "Steven", "Proctor",
                "1234567890", "Old Address");

        contact.setFirstName("John");
        contact.setAddress("New Address");

        assertEquals("12345", contact.getContactId());
    }

    // Reject invalid and blank first and last names during updates.
    @Test
    void testInvalidNameUpdates() {
        Contact contact = new Contact(
                "12345", "Steven", "Proctor",
                "1234567890", "Old Address");

        assertThrows(IllegalArgumentException.class, () ->
                contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setFirstName(""));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setFirstName("   "));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setFirstName("12345678901"));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setLastName(null));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setLastName(""));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setLastName("   "));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setLastName("12345678901"));
    }

    // Reject invalid phone numbers during updates.
    @Test
    void testInvalidPhoneUpdates() {
        Contact contact = new Contact(
                "12345", "Steven", "Proctor",
                "1234567890", "Old Address");

        assertThrows(IllegalArgumentException.class, () ->
                contact.setPhone(null));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setPhone(""));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setPhone("123456789"));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setPhone("12345678901"));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setPhone("12345abcde"));
    }

    // Reject invalid and blank addresses during updates.
    @Test
    void testInvalidAddressUpdates() {
        Contact contact = new Contact(
                "12345", "Steven", "Proctor",
                "1234567890", "Old Address");

        assertThrows(IllegalArgumentException.class, () ->
                contact.setAddress(null));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setAddress(""));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setAddress("   "));

        assertThrows(IllegalArgumentException.class, () ->
                contact.setAddress(
                        "1234567890123456789012345678901"));
    }
}