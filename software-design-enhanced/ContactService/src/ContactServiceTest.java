import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    // Create a fresh service and contact before each test.
    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact(
                "12345", "Steven", "Proctor",
                "1234567890", "123 Main Street");
    }

    // Verify a valid contact can be added and retrieved.
    @Test
    void testAddContact() {
        service.addContact(contact);

        assertSame(contact, service.getContact("12345"));
    }

    // Verify the service can store more than one contact.
    @Test
    void testAddMultipleContacts() {
        Contact secondContact = new Contact(
                "67890", "John", "Smith",
                "0987654321", "456 Oak Street");

        service.addContact(contact);
        service.addContact(secondContact);

        assertEquals("Steven",
                service.getContact("12345").getFirstName());

        assertEquals("John",
                service.getContact("67890").getFirstName());
    }

    // Verify duplicate IDs use the new custom exception.
    @Test
    void testDuplicateContactId() {
        service.addContact(contact);

        Contact duplicate = new Contact(
                "12345", "John", "Smith",
                "0987654321", "456 Oak Street");

        assertThrows(DuplicateContactException.class,
                () -> service.addContact(duplicate));

        // The original contact should remain unchanged.
        assertSame(contact, service.getContact("12345"));
    }

    // Verify a null contact cannot be added.
    @Test
    void testAddNullContact() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(null));
    }

    // Verify a contact can be deleted.
    @Test
    void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("12345");

        assertThrows(ContactNotFoundException.class,
                () -> service.getContact("12345"));
    }

    // Verify deleting an unknown contact uses the custom exception.
    @Test
    void testDeleteNonexistentContact() {
        assertThrows(ContactNotFoundException.class,
                () -> service.deleteContact("99999"));
    }

    // Verify missing contacts use the new not-found exception.
    @Test
    void testGetNonexistentContact() {
        assertThrows(ContactNotFoundException.class,
                () -> service.getContact("99999"));
    }

    // Verify all permitted fields can be updated.
    @Test
    void testUpdateContactFields() {
        service.addContact(contact);

        service.updateFirstName("12345", "John");
        service.updateLastName("12345", "Smith");
        service.updatePhone("12345", "0987654321");
        service.updateAddress("12345", "456 Oak Street");

        Contact updated = service.getContact("12345");

        assertEquals("John", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Oak Street", updated.getAddress());

        // The contact ID should never change.
        assertEquals("12345", updated.getContactId());
    }

    // Verify invalid updates are rejected and existing values are preserved.
    @Test
    void testInvalidContactUpdates() {
        service.addContact(contact);

        assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName("12345", null));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateLastName("12345", "12345678901"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("12345", "12345"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress(
                        "12345",
                        "1234567890123456789012345678901"));

        Contact unchanged = service.getContact("12345");

        assertEquals("Steven", unchanged.getFirstName());
        assertEquals("Proctor", unchanged.getLastName());
        assertEquals("1234567890", unchanged.getPhone());
        assertEquals("123 Main Street", unchanged.getAddress());
    }

    // Verify updates to a missing contact use the custom exception.
    @Test
    void testUpdateNonexistentContact() {
        assertThrows(ContactNotFoundException.class,
                () -> service.updateFirstName("99999", "John"));

        assertThrows(ContactNotFoundException.class,
                () -> service.updateLastName("99999", "Smith"));

        assertThrows(ContactNotFoundException.class,
                () -> service.updatePhone("99999", "0987654321"));

        assertThrows(ContactNotFoundException.class,
                () -> service.updateAddress("99999", "456 Oak Street"));
    }

    // Verify the service can use a separate repository implementation.
    @Test
    void testRepositoryConstructor() {
        ContactRepository repository = new InMemoryContactRepository();
        ContactService customService = new ContactService(repository);

        customService.addContact(contact);

        assertSame(contact, customService.getContact("12345"));
    }

    // Verify a null repository is rejected.
    @Test
    void testNullRepositoryRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new ContactService(null));
    }
}