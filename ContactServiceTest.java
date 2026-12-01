import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    @Test
    void addsContactAndRetrievesItById() {
        Contact contact = new Contact("1", "Alex", "Taylor", "9195551234", "Home");
        service.addContact(contact);
        assertSame(contact, service.getContact("1"));
    }

    @Test
    void rejectsDuplicateIdsAndNullContacts() {
        service.addContact(new Contact("1", "Alex", "Taylor", "9195551234", "Home"));
        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(new Contact("1", "Jordan", "Smith", "2125559876", "Work")));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void deletesContactById() {
        service.addContact(new Contact("1", "Alex", "Taylor", "9195551234", "Home"));
        service.deleteContact("1");
        assertNull(service.getContact("1"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("1"));
    }

    @Test
    void updatesAllPermittedFieldsWithoutChangingId() {
        service.addContact(new Contact("1", "Alex", "Taylor", "9195551234", "Home"));
        service.updateFirstName("1", "Jordan");
        service.updateLastName("1", "Smith");
        service.updatePhone("1", "2125559876");
        service.updateAddress("1", "New Address");
        Contact contact = service.getContact("1");
        assertAll(
            () -> assertEquals("1", contact.getContactId()),
            () -> assertEquals("Jordan", contact.getFirstName()),
            () -> assertEquals("Smith", contact.getLastName()),
            () -> assertEquals("2125559876", contact.getPhone()),
            () -> assertEquals("New Address", contact.getAddress())
        );
    }

    @Test
    void rejectsInvalidUpdates() {
        service.addContact(new Contact("1", "Alex", "Taylor", "9195551234", "Home"));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1", "12345678901"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "123"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1", null));
    }

    @Test
    void rejectsUpdatesForMissingContacts() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("missing", "Alex"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("missing", "Taylor"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("missing", "9195551234"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("missing", "Home"));
    }
}
