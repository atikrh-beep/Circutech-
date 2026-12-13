import java.util.Scanner;

// MAIN CLASS: menu, user input, and exception handling
public class CircuTechApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        HarvestBatch batch = new HarvestBatch("CT-101", "Dell XPS");
        batch.addComponent(new MemoryModule("RAM101", "Samsung", 5000, 95, "DDR4", 8, 3200, 1.2, 260));
        batch.addComponent(new StorageDrive("SSD101", "SanDisk", 7000, 90, "NVMe", "M", 512, 3, 42, 400, 500));
        batch.addComponent(new DisplayPanel("LCD101", "LG", 9000, 92, 1920, 1080, 30, 2, false));

        HostSlot[] slots = {
            new HostSlot("DDR4 Slot", "RAM", "DDR4", 1.2, 260, 3200, "", 0, 0, 0),
            new HostSlot("M.2 Slot", "STORAGE", "NVMe", 0, 0, 0, "M", 4, 0, 0),
            new HostSlot("Display Slot", "DISPLAY", "eDP", 0, 30, 0, "", 0, 1920, 1080)
        };

        while (true) {
            System.out.println("\n===== CIRCU TECH =====");
            System.out.println("1. View Inventory");
            System.out.println("2. Check Compatibility");
            System.out.println("3. Purchase Component");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = input.nextInt();
            if (choice == 1) {
                batch.displayBatchReport();
            } else if (choice == 2 || choice == 3) {
                batch.displaySelectionList();
                System.out.print("Enter component index: ");
                int index = input.nextInt();
                try {
                    if (index < 0 || index >= batch.getSize())
                        throw new IndexOutOfBoundsException();
                    HardwareComponent item = batch.getComponent(index);
                    if (item.evaluateHealthGrade().equals("GRADE_UNSAFE"))
                        throw new UnsafeComponentException("Component quarantined! Purchase blocked.");
                    item.isCompatibleWith(slots[index]);
                    if (choice == 2) {
                        System.out.println("\nCompatibility Check Successful!");
                        System.out.println("Component: " + item.getBrand());
                        System.out.println("Compatible Slot: " + slots[index].getSlotName());
                    } else {
                        System.out.println("\nPurchase Successful!");
                        System.out.println("Component: " + item.getBrand());
                        System.out.println("Final Price: ৳" + item.calculateDepreciatedPrice());
                    }
                } catch (IncompatibleHardwareException e) {
                    System.out.println(e.getMessage());
                } catch (UnsafeComponentException e) {
                    System.out.println(e.getMessage());
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Invalid component index!");
                }
            } else if (choice == 4) {
                System.out.println("Thank you for using CircuTech!");
                break;
            } else {
                System.out.println("Invalid option!");
            }
        }
        input.close();
    }
}
