import java.util.HashMap;

import java.util.Map;



public class ContactService {



    // Store contacts in memory, using the unique contact ID as the key.

    private final Map<String, Contact> contacts = new HashMap<>();



    // Add a contact only if its ID is not already in use.

    public void addContact(Contact contact) {

        if (contact == null) {

            throw new IllegalArgumentException("Contact cannot be null");

        }



        String contactId = contact.getContactId();



        if (contacts.containsKey(contactId)) {

            throw new IllegalArgumentException("Contact ID already exists");

        }



        contacts.put(contactId, contact);

    }



    // Find a contact by its ID.

    public Contact getContact(String contactId) {

        Contact contact = contacts.get(contactId);



        if (contact == null) {

            throw new IllegalArgumentException("Contact not found");

        }



        return contact;

    }



    // Delete the contact with the specified ID.

    public void deleteContact(String contactId) {

        if (contacts.remove(contactId) == null) {

            throw new IllegalArgumentException("Contact not found");

        }

    }



    // Update only the permitted fields. The contact ID never changes.

    public void updateFirstName(String contactId, String firstName) {

        getContact(contactId).setFirstName(firstName);

    }



    public void updateLastName(String contactId, String lastName) {

        getContact(contactId).setLastName(lastName);

    }



    public void updatePhone(String contactId, String phone) {

        getContact(contactId).setPhone(phone);

    }



    public void updateAddress(String contactId, String address) {

        getContact(contactId).setAddress(address);

    }

}