import java.util.*;

class Ride {
    int bookingId;
    String customerName;
    String pickup;
    String destination;
    double distance;
    double fare;
    String status;

    Ride(int bookingId, String customerName,
         String pickup, String destination, double distance) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.pickup = pickup;
        this.destination = destination;
        this.distance = distance;
        this.fare = distance * 15;
        this.status = "Booked";
    }

    void displayRide() {
        System.out.println("\n--------------------------");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Pickup: " + pickup);
        System.out.println("Destination: " + destination);
        System.out.println("Distance: " + distance + " KM");
        System.out.println("Fare: Rs." + fare);
        System.out.println("Status: " + status);
        System.out.println("--------------------------");
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Ride> rideList = new ArrayList<>();
    static HashMap<Integer, Ride> rideMap = new HashMap<>();

    static int nextId = 101;

    static void bookRide() {

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Pickup Location: ");
        String pickup = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter Distance in KM: ");
        double distance = sc.nextDouble();
        sc.nextLine();

        if (distance <= 0) {
            System.out.println("Invalid Distance!");
            return;
        }

        Ride r = new Ride(nextId, name, pickup,
                          destination, distance);

        rideList.add(r);
        rideMap.put(nextId, r);

        System.out.println("\nRide Booked Successfully!");
        System.out.println("Booking ID: " + nextId);
        System.out.println("Total Fare: Rs." + r.fare);

        nextId++;
    }

    static void viewRides() {

        if (rideList.isEmpty()) {
            System.out.println("No Rides Available!");
            return;
        }

        for (Ride r : rideList) {
            r.displayRide();
        }
    }

    static void searchRide() {

        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Ride r = rideMap.get(id);

        if (r != null) {
            r.displayRide();
        } else {
            System.out.println("Booking Not Found!");
        }
    }

    static void cancelRide() {

        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Ride r = rideMap.get(id);

        if (r != null && r.status.equals("Booked")) {
            r.status = "Cancelled";
            System.out.println("Ride Cancelled Successfully!");
        } else {
            System.out.println("Invalid ID or Already Cancelled!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== RIDE BOOKING SYSTEM =====");
            System.out.println("1. Book Ride");
            System.out.println("2. View All Rides");
            System.out.println("3. Search Ride");
            System.out.println("4. Cancel Ride");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    bookRide();
                    break;

                case 2:
                    viewRides();
                    break;

                case 3:
                    searchRide();
                    break;

                case 4:
                    cancelRide();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
