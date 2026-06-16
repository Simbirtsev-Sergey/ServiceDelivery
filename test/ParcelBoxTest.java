import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import parcel.StandardParcel;
import box.ParcelBox;

class ParcelBoxTest {
    private final ParcelBox<StandardParcel> box = new ParcelBox<>(52);

    @Test
    void shouldAddTheParcelToTheListWhenWeightIs42() {
        StandardParcel standardParcel = new StandardParcel("Футболка", 42, "Москва", 1);
        box.addParcel(standardParcel);
        assertEquals(1, box.getSize());
    }


    @Test
    void shouldAddTheParcelToTheListWhenWeightIs52() {
        StandardParcel standardParcel = new StandardParcel("Футболка", 52, "Москва", 1);
        box.addParcel(standardParcel);
        assertEquals(1, box.getSize());
    }

    @Test
    void notShouldAddTheParcelToTheListWhenWeightIs62() {
        StandardParcel standardParcel = new StandardParcel("Футболка", 62, "Москва", 1);
        box.addParcel(standardParcel);
        assertEquals(0, box.getSize());
    }
}