package parcel;

public class FragileParcel extends Parcel {
    private static final int BASE_COST = 3;

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public int getCost() {
        return BASE_COST;
    }

    @Override
    public int calculateDeliveryCost() {
        return getWeight() * BASE_COST;
    }
}
