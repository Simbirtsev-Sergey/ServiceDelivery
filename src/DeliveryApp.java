import box.ParcelBox;
import enums.TypeParcel;
import parcel.FragileParcel;
import parcel.Parcel;
import parcel.PerishableParcel;
import parcel.StandardParcel;
import tracking.Trackable;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> allTrackable = new ArrayList<>();

    private static final int MAX_WEIGHT = 52;

    private static final ParcelBox<StandardParcel> boxWithStandardParcel = new ParcelBox(MAX_WEIGHT);
    private static final ParcelBox<FragileParcel> boxWithFragileParcel = new ParcelBox(MAX_WEIGHT);
    private static final ParcelBox<PerishableParcel> boxWithPerishableParcel = new ParcelBox(MAX_WEIGHT);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    changeLocation();
                    break;
                case 5:
                    showContentsTheBox();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — SMS- оповещение");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Какой тип посылки собираетесь отправить? (STANDARD, FRAGILE, PERISHABLE)");
        String type = scanner.nextLine();
        if (!TypeParcel.contains(type)) {
            System.out.println("Ошибка! вы ввели неправильное значение!");
            return;
        }
        System.out.println("Введите краткое описание посылки: ");
        String description = scanner.nextLine();

        System.out.println("Введите вес посылки: ");
        int weight = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите адрес назначения посылки: ");
        String deliveryAddress = scanner.nextLine();

        System.out.println("Введите день месяца, в который посылка была отправлена : ");
        int sendDay = Integer.parseInt(scanner.nextLine());

        Parcel parcel;
        if (type.equals(TypeParcel.PERISHABLE.toString())) {
            System.out.println("Введите срок в днях, за который посылка не испортится : ");
            int timeToLive = Integer.parseInt(scanner.nextLine());
            parcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
            Trackable track = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
            allTrackable.add(track);
            boxWithPerishableParcel.addParcel((PerishableParcel) parcel);

        }
        else if (type.equals(TypeParcel.STANDARD.toString())) {
            parcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
            boxWithStandardParcel.addParcel((StandardParcel) parcel);
        }
        else {
            parcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
            boxWithFragileParcel.addParcel((FragileParcel) parcel);
        }
        allParcels.add(parcel);
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int sum = 0;
        for (Parcel parcel : allParcels) {
            sum += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость всех посылок равна " + sum);
    }

    private static void changeLocation() {
        System.out.println("Введите новое расположение посылки: ");
        String newLocation = scanner.nextLine();
        for (Trackable track : allTrackable) {
            track.reportStatus(newLocation);
        }
    }

    private static void showContentsTheBox() {
        System.out.println("Какой тип посылки собираетесь отправить? (STANDARD, FRAGILE, PERISHABLE)");
        String type = scanner.nextLine();
        if (!TypeParcel.contains(type)) {
            System.out.println("Ошибка! вы ввели неправильное значение!");
            return;
        }
        if (type.equals(TypeParcel.PERISHABLE.toString())) {
            boxWithPerishableParcel.showBox();
        }
        else if (type.equals(TypeParcel.STANDARD.toString())) {
            boxWithStandardParcel.showBox();
        }
        else {
            boxWithFragileParcel.showBox();
        }
    }
}