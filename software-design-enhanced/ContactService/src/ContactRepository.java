import java.util.Collection;

public interface ContactRepository {

    void save(Contact contact);

    Contact findById(String contactId);

    void deleteById(String contactId);

    boolean existsById(String contactId);

    Collection<Contact> findAll();
}