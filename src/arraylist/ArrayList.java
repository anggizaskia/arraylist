import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class arrayList {
    private static List<String> members = new ArrayList<>();
    private static List<String> positions = new ArrayList<>();
    private static List<String> specialties = new ArrayList<>();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        do {
            showMenu();
            choice = input.nextInt();
            input.nextLine();  

            switch (choice) {
                case 1:
                    inputData(input);
                    break;
                case 2:
                    showData();
                    break;
                case 3:
                    deleteData(input);
                    break;
                case 4:
                    System.out.println("Thank you for using the program!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("1. Input Data");
        System.out.println("2. Show Data");
        System.out.println("3. Delete Data");
        System.out.println("4. Exit");
        System.out.print("Your choice: ");
    }

    private static void inputData(Scanner scanner) {
        System.out.print("Name: ");
        members.add(scanner.nextLine());
        System.out.print("Pass: ");
        positions.add(scanner.nextLine());
        System.out.print("Phone: ");
        specialties.add(scanner.nextLine());
        System.out.println("New Data is added");
    }

    private static void showData() {
        if (members.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        System.out.println("=======================================================================");
        System.out.printf("%-5s| %-15s| %-15s| %-15s\n", "No.", "Name", "Pass", "Phone");
        System.out.println("=======================================================================");

        for (int i = 0; i < members.size(); i++) {
            System.out.printf("%-5d| %-15s| %-15s| %-15s\n", (i + 1), members.get(i), positions.get(i), specialties.get(i));
        }

        System.out.println("=======================================================================");
    }

    private static void deleteData(Scanner scanner) {
        if (members.isEmpty()) {
            System.out.println("No data to delete.");
            return;
        }

        showData();
        System.out.print("Enter the data number to delete: ");
        int indexToDelete = scanner.nextInt() - 1;
        scanner.nextLine();

        if (indexToDelete >= 0 && indexToDelete < members.size()) {
            members.remove(indexToDelete);
            positions.remove(indexToDelete);
            specialties.remove(indexToDelete);
            System.out.println("Data successfully deleted.");
        } else {
            System.out.println("Invalid data number.");
        }
    }
}