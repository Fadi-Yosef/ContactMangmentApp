import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import se.lexicon.ContactDAO;
public class ContactDAOTest {

    @Test
    void testAddContact() {

        ContactDAO dao = new ContactDAO();

        boolean result = dao.addContact("Simon", "0712345678");

        assertTrue(result);
    }

    @Test
    void testDuplicateContact() {

        ContactDAO dao = new ContactDAO();

        dao.addContact("Simon", "0712345678");
        boolean result = dao.addContact("Simon", "0712345678");

        assertFalse(result);
    }

    @Test
    void testInvalidMobile() {

        ContactDAO dao = new ContactDAO();

        boolean result = dao.addContact("Test", "123");

        assertFalse(result);
    }
}
