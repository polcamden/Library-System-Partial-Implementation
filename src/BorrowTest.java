
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BorrowTest {
    private Member member;
    private Item item;
    private Item item2;
    private StaffSystem sys;

    private ByteArrayOutputStream errContent;
    private PrintStream originalErr;

    final int itemCount = 1;

    @BeforeEach
    public void setUp() {
        originalErr = System.err;

        member = new Member("test@test.test", "EEE123456", "bobby");
        item = new Item("author", "description", "123-456-789", "1", "book", "Test Book", itemCount);
        item2 = new Item("author", "description", "123-456-789", "2", "book", "Test Book 2", 0);

        MemberManager.resetInstance();
        Catalog.resetInstance();

        MemberManager.getInstance().addMember(member);
        Catalog.getInstance().addItem(item);
        Catalog.getInstance().addItem(item2);

        sys = new StaffSystem();

        errContent = new ByteArrayOutputStream();

        System.setErr(new PrintStream(errContent));
    }

    private void assertNoError() {
        System.err.flush();
        assertTrue(errContent.toString().isEmpty(),
                "Unexpected error: " + errContent);
    }

    private void assertHasError() {
        System.err.flush();
        assertFalse(errContent.toString().isEmpty(),
                "Unexpected error: " + errContent);
    }

    /// StartNewBorrow TESTS
    @Test
    public void startNewBorrow_Test() {
        sys.startNewBorrow("EEE123456");

        assertNoError();
    }

    @Test
    public void startNewBorrow_Twice_Test() {
        sys.startNewBorrow("EEE123456");
        sys.startNewBorrow("EEE123456");

        assertHasError();
    }

    @Test
    public void startNewBorrow_BadUser_Test() {
        sys.startNewBorrow("XXXXXXXX");

        assertHasError();
    }

    /// additemToCart TESTS
    @Test
    public void addItemToCart_Test() {
        sys.startNewBorrow("EEE123456");
        sys.addItemToCart("1");

        assertNoError();
    }

    @Test
    public void addItemToCart_WithoutCart_Test() {
        sys.addItemToCart("1");

        assertHasError();
    }

    @Test
    public void addItemToCart_Nonexistant_Test() {
        sys.startNewBorrow("EEE123456");
        sys.addItemToCart("1000000000000");

        assertHasError();
    }

    /// Confirm TESTS
    @Test
    public void confirmBorrow_Test() {
        sys.startNewBorrow("EEE123456");
        sys.addItemToCart("1");
        sys.ConfirmCart();

        assertNoError();
        assertNotNull(item.getLoanOfMember(member));
        assertEquals(itemCount - 1, item.availableCopies());
    }

    @Test
    public void confirmBorrow_Unavalible_Test() {
        sys.startNewBorrow("EEE123456");
        sys.addItemToCart("2");
        sys.ConfirmCart();

        assertHasError();
    }
    
    @Test
    public void confirmBorrow_WithoutCart_Test() {
        sys.ConfirmCart();

        assertHasError();
    }

    @Test
    public void confirmBorrow_Empty_Test() {
        sys.startNewBorrow("EEE123456");
        sys.ConfirmCart();

        assertHasError();
    }
}