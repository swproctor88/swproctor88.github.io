import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class InMemoryContactRepository implements ContactRepository {

    private final Map<String, Contact> contacts = new HashMap<>();

    @Override
    public void save(Contact contact) {
        contacts.put(contact.getContactId(), contact);
    }

    @Override
    public Contact findById(String contactId) {
        return contacts.get(contactId);
    }

    @Override
    public void deleteById(String contactId) {
        contacts.remove(contactId);
    }

    @Override
    public boolean existsById(String contactId) {
        return contacts.containsKey(contactId);
    }

    @Override
    public Collection<Contact> findAll() {
        return contacts.values();
    }
}