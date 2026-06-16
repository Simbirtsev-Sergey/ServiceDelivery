package box;

import parcel.Parcel;
import parcel.PerishableParcel;

import java.util.List;
import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
    private final List<T> box = new ArrayList<>();
    private final int maxWeight;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (maxWeight < parcel.getWeight()) {
            System.out.println("Добавление невозможно! Вес посылки превышает максимаотный допустимый вес коробки");
            return;
        }
        box.add(parcel);
    }

    public List<T> getAllParcels() {
        return box;
    }

    public int getMaxWeight() {
        return maxWeight;
    }

    public void showBox() {
        for (T element : box) {
            System.out.println("Вес полылки: " + element.getWeight());
            System.out.println("Адрес доставки:" + element.getDeliveryAddress());
            System.out.println("Стоимость: " + element.getCost());
            System.out.println("День месяца, в который посылка была отправлена: " + element.getSendDay());
            if (element instanceof PerishableParcel) {
                System.out.println("Срок в днях, за который посылка не испортится"
                        + ((PerishableParcel) element).getTimeToLive());
            }
        }
    }

    public int getSize() {
        return box.size();
    }
}