public class ContactService {

    private final ContactRepository repository;

    // Default constructor uses the in-memory repository.
    public ContactService() {
        this(new InMemoryContactRepository());
    }

    // Allow a repository to be provided for easier testing and future changes.
    public ContactService(ContactRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository cannot be null");
        }

        this.repository = repository;
    }

    // Add a contact only if its ID is not already in use.
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        String contactId = contact.getContactId();

        if (repository.existsById(contactId)) {
            throw new DuplicateContactException("Contact ID already exists: " + contactId);
        }

        repository.save(contact);
    }

    // Find a contact by its ID.
    public Contact getContact(String contactId) {
        ContactValidator.validateContactId(contactId);

        Contact contact = repository.findById(contactId);

        if (contact == null) {
            throw new ContactNotFoundException("Contact not found: " + contactId);
        }

        return contact;
    }

    // Delete the contact with the specified ID.
    public void deleteContact(String contactId) {
        ContactValidator.validateContactId(contactId);

        if (!repository.existsById(contactId)) {
            throw new ContactNotFoundException("Contact not found: " + contactId);
        }

        repository.deleteById(contactId);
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