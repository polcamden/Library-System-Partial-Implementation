import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
 
public class BorrowReturnTests {
    private Member member;
    private Item item;
    private StaffSystem sys;

    private ByteArrayOutputStream errContent;
    private PrintStream originalErr;

    final int itemCount = 2;

    @BeforeEach
    public void setUp() {
        originalErr = System.err;
        
        member = new Member("test@test.test", "EEE123456", "bobby");
        item = new Item("author", "description", "123-456-789", "1", "book", "Test Book", itemCount);

        MemberManager.resetInstance();
        Catalog.resetInstance();

        MemberManager.getInstance().addMember(member);
        Catalog.getInstance().addItem(item);

        sys = new StaffSystem();

        errContent = new ByteArrayOutputStream();
        System.setErr(new PrintStream(errContent));
    }

    private void assertNoError() {
        System.err.flush();
        assertTrue(errContent.toString().isEmpty(),
                "Unexpected error: " + errContent);
    }

    @Test
    public void BorrowReturn_OneItem_Test() {
        //borrow
        sys.startNewBorrow("EEE123456");
        sys.addItemToCart("1");
        sys.ConfirmCart();
        
        // check cart confirmed correctly
        assertNoError();
        assertNotNull(item.getLoanOfMember(member));
        assertEquals(itemCount - 1, item.availableCopies());
        
        // return
        sys.startNewReturn("EEE123456");
        sys.addItemToCart("1");
        sys.ConfirmCart();

        // check item returned properly
        assertNoError();
        assertNull(item.getLoanOfMember(member));
        assertEquals(itemCount, item.availableCopies());
    }
}