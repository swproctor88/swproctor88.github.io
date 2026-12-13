import static org.junit.jupiter.api.Assertions.*;



import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;



public class ContactServiceTest {



    private ContactService service;

    private Contact contact;



    // Create a fresh service and contact before every test.

    @BeforeEach

    void setUp() {

        service = new ContactService();

        contact = new Contact(

                "12345", "Steven", "Proctor",

                "1234567890", "123 Main Street");

    }



    // Verify that a contact can be added and retrieved by ID.

    @Test

    void testAddContact() {

        service.addContact(contact);



        assertSame(contact, service.getContact("12345"));

    }



    // Verify that the service can store multiple contacts with different IDs.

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



    // Duplicate contact IDs must be rejected.

    @Test

    void testDuplicateContactId() {

        service.addContact(contact);



        Contact duplicate = new Contact(

                "12345", "John", "Smith",

                "0987654321", "456 Oak Street");



        assertThrows(IllegalArgumentException.class,

                () -> service.addContact(duplicate));



        // The original contact must remain unchanged.

        assertSame(contact, service.getContact("12345"));

    }



    // A null contact cannot be added.

    @Test

    void testAddNullContact() {

        assertThrows(IllegalArgumentException.class,

                () -> service.addContact(null));

    }



    // Verify that a contact can be deleted using its ID.

    @Test

    void testDeleteContact() {

        service.addContact(contact);

        service.deleteContact("12345");



        assertThrows(IllegalArgumentException.class,

                () -> service.getContact("12345"));

    }



    // Deleting a nonexistent contact must be rejected.

    @Test

    void testDeleteNonexistentContact() {

        assertThrows(IllegalArgumentException.class,

                () -> service.deleteContact("99999"));

    }



    // Looking up an unknown ID must be rejected.

    @Test

    void testGetNonexistentContact() {

        assertThrows(IllegalArgumentException.class,

                () -> service.getContact("99999"));

    }



    // Verify that all four permitted fields can be updated.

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



        // Updating fields must never change the contact ID.

        assertEquals("12345", updated.getContactId());

    }



    // Invalid updates must be rejected and preserve existing values.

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

                () -> service.updateAddress("12345",

                        "1234567890123456789012345678901"));



        Contact unchanged = service.getContact("12345");



        assertEquals("Steven", unchanged.getFirstName());

        assertEquals("Proctor", unchanged.getLastName());

        assertEquals("1234567890", unchanged.getPhone());

        assertEquals("123 Main Street", unchanged.getAddress());

    }



    // Updating a contact that does not exist must be rejected.

    @Test

    void testUpdateNonexistentContact() {

        assertThrows(IllegalArgumentException.class,

                () -> service.updateFirstName("99999", "John"));



        assertThrows(IllegalArgumentException.class,

                () -> service.updateLastName("99999", "Smith"));



        assertThrows(IllegalArgumentException.class,

                () -> service.updatePhone("99999", "0987654321"));



        assertThrows(IllegalArgumentException.class,

                () -> service.updateAddress("99999", "456 Oak Street"));

    }

}