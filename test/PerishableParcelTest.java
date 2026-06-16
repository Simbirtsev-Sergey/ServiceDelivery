import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import parcel.PerishableParcel;

public class PerishableParcelTest {
    private static PerishableParcel perishableParcel;
    @BeforeEach
    public void beforeEah() {
        perishableParcel = new PerishableParcel("Шарф", 30, "Волгоград", 10, 5);
    }

    @Test
    public void shouldNotSpoilWhenCurrentDayIs14() {
        assertFalse(perishableParcel.isExpired(14));

    }

    @Test
    public void shouldSpoilWhenCurrentDayIs15() {
        assertFalse(perishableParcel.isExpired(15));
    }

    @Test
    public void shouldSpoilWhenCurrentDayIs20() {
        assertTrue(perishableParcel.isExpired(20));
    }
}