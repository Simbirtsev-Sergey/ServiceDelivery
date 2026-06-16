import org.junit.jupiter.api.*;
import parcel.PerishableParcel;
import static org.junit.jupiter.api.Assertions.*;

import parcel.FragileParcel;
import parcel.StandardParcel;


class ParcelTest {

    @Test
    public void shouldCalculateShippingCostForStandardParcel() {
        StandardParcel standardParcel = new StandardParcel("Футболка", 7, "Москва", 1);
        assertEquals(14, standardParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCalculateShippingCostForPerishableParcel() {
        PerishableParcel perishableParcel = new PerishableParcel("Огурцы", 30, "Волгоград", 10, 5);
        assertEquals(120, perishableParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCalculateShippingCostForFragileParcel() {
        FragileParcel fragileParcel = new FragileParcel("Монитор", 11, "Казань", 1);
        assertEquals(33, fragileParcel.calculateDeliveryCost());
    }
}