package APP;

import java.util.Scanner;
import DATA_STRUCTURE.MyPriorityQueue;  

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MyPriorityQueue<DeliveryPackage> pq = new MyPriorityQueue<>();

        int choice;

        while (true) {

            System.out.println("\n==============================");
            System.out.println("  DELIVERY MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add Delivery Package");
            System.out.println("2. Remove Next Delivery");
            System.out.println("3. Update Priority");
            System.out.println("4. View All Deliveries");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Package ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter Priority (lower = quicker): ");
                    int p = sc.nextInt();

                    pq.add(new DeliveryPackage(id, desc, p));
                    System.out.println("Package added!");
                    break;

                case 2:
                    DeliveryPackage delivered = pq.poll();
                    if (delivered == null)
                        System.out.println("No packages to deliver!");
                    else
                        System.out.println("Delivered: " + delivered);
                    break;

                case 3:
                    System.out.print("Enter Package ID to update: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter New Priority: ");
                    int np = sc.nextInt();

                    boolean found = false;

                    for (DeliveryPackage pkg : pq) {
                        if (pkg.id == uid) {
                            pq.remove(pkg); 
                            pkg.priority = np;
                            pq.add(pkg);      
                            found = true;
                            System.out.println("Priority updated!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Package not found!");
                    }
                    break;

                case 4:
                    if (pq.isEmpty()) {
                        System.out.println("No deliveries pending!");
                    } else {
                        for (DeliveryPackage pkg : pq) {
                            System.out.println(pkg);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
