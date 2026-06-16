package parcel;

import tracking.Trackable;

public class PerishableParcel extends Parcel implements Trackable {
    private static final int BASE_COST = 4;
    private final int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    @Override
    public int getCost() {
        return BASE_COST;
    }

    public boolean isExpired(int currentDay) {
        return getSendDay() + timeToLive < currentDay;
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка <<" + getDescription() + ">> изменила местоположение на " + newLocation);
    }

    @Override
    public int calculateDeliveryCost() {
        return getWeight() * BASE_COST;
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка <<" + getDescription() + ">> обернута а защитную пленку");
    }

    public int getTimeToLive() {
        return timeToLive;
    }
}
