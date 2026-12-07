import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
 
public class ReservationTests {
    private Member member;
    private Item item;
    private MemberSystem memSys;

    private ByteArrayOutputStream errContent;
    private PrintStream originalErr;

    final int itemCount = 1;

    @BeforeEach
    public void setUp() {
        originalErr = System.err;
        
        member = new Member("test@test.test", "EEE123456", "bobby");
        item = new Item("author", "description", "123-456-789", "1", "book", "Test Book", itemCount);

        MemberManager.resetInstance();
        Catalog.resetInstance();

        MemberManager.getInstance().addMember(member);
        Catalog.getInstance().addItem(item);

        memSys = new MemberSystem();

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
    public void startReserveItem_Test() {
        ArrayList<LocalDate> times = memSys.startReserveItem("1");

        assertNoError();
        assertEquals(times.size(), 14); // 14 day look ahead and the item should be available for each day
    }

    @Test
    public void reserveItem_Test() {
        memSys.ReserveItem("EEE123456", "1", LocalDate.now());

        assertNoError();
        assertNotNull(item.getReservationOfMember(member));
    }

    @Test
    public void reserveItem_CheckStart_Test() {
        memSys.ReserveItem("EEE123456", "1", LocalDate.now());

        assertNoError();
        assertNotNull(item.getReservationOfMember(member));

        ArrayList<LocalDate> times = memSys.startReserveItem("1");

        assertNoError();
        assertEquals(times.size(), 13);
    }

    @Test
    public void startReserveItem_BadItem_Test() {
        ArrayList<LocalDate> times = memSys.startReserveItem("X");

        assertHasError();
        assertNull(times);
    }

    @Test
    public void teserveItem_BadUser_Test() {
        memSys.ReserveItem("XXXXXXX", "1", LocalDate.now());

        assertHasError();
        assertNull(item.getReservationOfMember(member));
    }
}