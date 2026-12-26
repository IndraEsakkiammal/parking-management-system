import java.util.*;

public class parking {
    static List<slot> park = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter the Number of parking slots:");
        int parkingSlot = sc.nextInt();

        initializeparkings(parkingSlot);

        while (true) {
            System.out.println("\n1.Book Parking\n2.Release Parking\n3.Display Parking\n4.Exit");
            System.out.print("Enter your choice:");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bookParking();
                    break;
                case 2:
                    releaseParking();
                    break;
                case 3:
                    displayParking();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void initializeparkings(int n) {
        for (int i = 1; i <= n; i++) {
            park.add(new slot("S" + i));
        }
    }

    public static void bookParking() {
        // boolean isSlotAvailable = false;
        for (slot st : park) {
            if (st.status.equals("unoccupied")) {
                // isSlotAvailable = true;
                System.out.println("Available Parking Space id:" + st.id);
                System.out.println("Enter the Vehicle Number:");
                int vehiclenum = sc.nextInt();
                st.vehNum = vehiclenum;

                System.out.println("Enter the Time of Parking:");
                int starttime = sc.nextInt();
                st.timeOfPark = starttime;
                st.status = "occupied";
                return;
            }
        }
        System.out.println("No Parking Available");
    }

    public static void releaseParking() {

        System.out.println("Enter the Vehicle number:");
        int releaseNum = sc.nextInt();
        for (slot vt : park) {
            if (vt.vehNum == releaseNum) {
                System.out.println("Enter the Release time of Parking:");
                int endtime = sc.nextInt();
                int start = vt.timeOfPark;
                int fare = vt.calculateFare(start, endtime);
                System.out.println("Your Parking Fee: " + fare);
                System.out.println("Enter the Parking Amount: ");
                int amt = sc.nextInt();
                if (fare == amt) {
                    System.out.println("Thanks for coming");
                    vt.status = "unoccupied";
                    vt.vehNum = 0;
                    vt.timeOfPark = 0;
                    return;
                } else {
                    System.out.println("Parking amount is wrongly entered");
                    return;
                }

            }
        }
        System.out.println("Vehcile number mismatch, Check your vehicle number");
    }

    public static void displayParking() {
        for (slot st : park) {
            System.out.println("Slot Number:" + st.id);
            System.out.println("Vehicle Number:" + st.vehNum);
            System.out.println("Time of Parking:" + st.timeOfPark);
            System.out.println("Status:" + st.status);
            System.out.println();
        }
    }
}
