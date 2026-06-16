package parcel;

public class StandardParcel extends Parcel {
    private static final int BASE_COST = 2;

    @Override
    public int getCost() {
        return BASE_COST;
    }

    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public int calculateDeliveryCost() {
        return getWeight() * BASE_COST;
    }
}
