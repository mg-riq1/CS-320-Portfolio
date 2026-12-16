import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    public void deleteContact(String contactId) {
        if (contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact not found");
        }
    }

    public void updateContact(String contactId, String firstName, String lastName, String phone, String address) {
        Contact c = getContact(contactId);
        if (c == null) {
            throw new IllegalArgumentException("Contact not found");
        }
        // validate everything first so a bad value doesn't leave a half-updated contact
        new Contact(contactId, firstName, lastName, phone, address);
        c.setFirstName(firstName);
        c.setLastName(lastName);
        c.setPhone(phone);
        c.setAddress(address);
    }

    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }
}
