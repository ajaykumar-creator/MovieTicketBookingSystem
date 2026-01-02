package MovieTicketBookingSystem;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ViewerInterface viewer1 = new Viewer();

        System.out.println("VIEWER1----------------");
        System.out.println("Enter number of seats: ");
        viewer1.setNumberOfSeats(new BigInteger(scanner.nextLine()).intValue());

        System.out.println("Enter screen type (GOLD/SILVER): ");
        viewer1.setScreenType(scanner.nextLine());

        System.out.println("Want snacks? (YES/NO): ");
        viewer1.setWantSnacks(scanner.nextLine());

        System.out.println("Enter snack quantity: ");
        viewer1.setSnackQuantity(new BigInteger(scanner.nextLine()).intValue());

        ViewerInterface viewer2 = new Viewer();

        System.out.println("VIEWER2----------------");
        System.out.println("Enter number of seats: ");
        viewer2.setNumberOfSeats(new BigInteger(scanner.nextLine()).intValue());

        System.out.println("Enter screen type (GOLD/SILVER): ");
        viewer2.setScreenType(scanner.nextLine());

        System.out.println("Want snacks? (YES/NO): ");
        viewer2.setWantSnacks(scanner.nextLine());

        System.out.println("Enter snack quantity: ");
        viewer2.setSnackQuantity(new BigInteger(scanner.nextLine()).intValue());


        if (viewer1.getScreenType().equalsIgnoreCase("GOLD")) {

            ScreenInterface gold = new GoldScreen("MG123", 500, 150, viewer1);
            viewer1.getScreen()[0] = gold;

            System.out.println("BookingID:");
            System.out.println(gold.getBookingId());

            gold.calculateTicketPrice();
            gold.calculateSnackPrice();
            gold.generateBill();
            gold.applyDiscount();
        }
        else if (viewer1.getScreenType().equalsIgnoreCase("SILVER")) {

            ScreenInterface silver = new SilverScreen("MS123", 200, 80, viewer1);
            viewer1.getScreen()[1] = silver;

            System.out.println("BookingID:");
            System.out.println(silver.getBookingId());

            silver.calculateTicketPrice();
            silver.calculateSnackPrice();
            silver.generateBill();
            silver.applyDiscount();
        }
        else {
            System.out.println("VIEWER1----------------");
            System.out.println("Screen type is not valid");
        }

        
        if (viewer2.getScreenType().equalsIgnoreCase("GOLD")) {

            ScreenInterface gold = new GoldScreen("MG124", 500, 150, viewer2);
            viewer2.getScreen()[0] = gold;

            System.out.println("BookingID:");
            System.out.println(gold.getBookingId());

            gold.calculateTicketPrice();
            gold.calculateSnackPrice();
            gold.generateBill();
            gold.applyDiscount();
        }
        else if (viewer2.getScreenType().equalsIgnoreCase("SILVER")) {

            ScreenInterface silver = new SilverScreen("MS124", 200, 80, viewer2);
            viewer2.getScreen()[1] = silver;

            System.out.println("BookingID:");
            System.out.println(silver.getBookingId());

            silver.calculateTicketPrice();
            silver.calculateSnackPrice();
            silver.generateBill();
            silver.applyDiscount();
        }
        else {
            System.out.println("VIEWER2----------------");
            System.out.println("Screen type is not valid");
        }
    }
}
