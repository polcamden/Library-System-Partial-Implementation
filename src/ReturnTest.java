import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
 
public class ReturnTest {
    private Member member;
    private Member member2;
    private Item item;
    private Item item2;
    private StaffSystem sys;

    private ByteArrayOutputStream errContent;
    private PrintStream originalErr;

    final int itemCount = 2;
    final int item2Count = 2;

    @BeforeEach
    public void setUp() {
        originalErr = System.err;
        
        member = new Member("test@test.test", "EEE123456", "bobby");
        member2 = new Member("test@test.test", "EXE123456", "billy");
        item = new Item("author", "description", "123-456-789", "1", "Test Book", "title", itemCount);
        item2 = new Item("author", "description", "123-456-789", "2", "Test Book 2", "title", item2Count);

        Loan loan = new Loan(member2, item);
        loan.submitSelf();

        loan = new Loan(member, item);
        loan.submitSelf();

        MemberManager.resetInstance();
        Catalog.resetInstance();

        MemberManager.getInstance().addMember(member2);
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

    @Test
    public void confirmReturn_Test() {
        sys.startNewReturn("EEE123456");
        sys.addItemToCart("1");
        sys.ConfirmCart();

        assertNoError();
        assertNull(item.getLoanOfMember(member));
        assertEquals(itemCount - 1, item.availableCopies());
    }

    @Test
    public void startReturn_BadUser_Test() {
        sys.startNewReturn("XXXXXXXX");
        sys.addItemToCart("1");
        sys.ConfirmCart();

        assertHasError();
    }

    @Test
    public void confirmReturn_NoLoan_Test() {
        sys.startNewReturn("EEE123456");
        sys.addItemToCart("2");
        sys.ConfirmCart();

        assertHasError();
        
        assertNotNull(item.getLoanOfMember(member));
        assertEquals(itemCount - 2, item.availableCopies());
    }

    @Test
    public void confirmReturn_Empty_Test() {
        sys.startNewReturn("EEE123456");
        sys.ConfirmCart();

        assertHasError();
        
        assertNotNull(item.getLoanOfMember(member));
        assertEquals(itemCount - 2, item.availableCopies());
    }
}