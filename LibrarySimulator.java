/*
    Student Names/IDs:  
    bader mohammed alshihre/446102136 (Leader) 
    Salman Khalid Alakasi/446106901
    Abdulaziz mohammed Aldawish/446103796 
*/

import java.util.Scanner;
public class LibrarySimulator {

    static final int MAX_BORROW = 5;    // max books a user can borrow
    static double totalRevenue = 0.0;   // total revenue generated
    static int globalBorrowOps = 0;     // total borrow operations
    static int globalReturnOps = 0;     // total return operations
    static final int adminPin = 1234;   // predefined admin pin

    static int[] userIDs = {1, 2, 3};
    static String[] userNames = {"bader", "Salman", "Abdulaziz"};
    static Member[] members = new Member[userIDs.length];

    static Scanner read = new Scanner(System.in);

    // members initialization
    static {
        for (int i = 0; i < userIDs.length; i++) {
            members[i] = new Member(userIDs[i], userNames[i], 0);
        }
    }
    // user list display
    static void userList() {
        System.out.println("\n--- User List ---");
        for (Member m : members) {
            m.displayIDName();
        }
        System.out.print("Select a user by ID: ");
    }
    // get member by ID
    static Member getMemberById(int id) {
        for (Member m : members) {
            if (m.getID() == id) {
                return m;
            }
        }
        return null;
    }

    //Admin menu
    static void admin() {
        System.out.println("\nAccessing Admin Menu");
        System.out.print("Enter Admin Pin: ");
        int pin = read.nextInt();
        read.nextLine(); // consume newline

        if (pin != adminPin) {
            System.out.println("Invalid admin pin. Access denied.");
            return;
        }

        System.out.println("Access granted. Welcome Admin.");

        while (true) {
            adminMenu();
            String choice = read.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n-- Users Statistics --");
                    for (Member m : members) {
                        m.displayStatistics();
                        System.out.println();
                    }
                    break;

                case "2":
                    System.out.println("\n-- Library Totals --");
                    System.out.printf("Total Revenue: %.2f%n", totalRevenue);
                    System.out.printf("Ops -> Borrow: %d, Return: %d%n",
                            globalBorrowOps, globalReturnOps);
                    break;

                case "3":
                    System.out.println("Switching to User Menu...");
                    userFlow();
                    break;

                case "4":
                    System.out.println("Exiting program. Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    // userDAta flow
    static void userFlow() {
        while (true) {
            userList();
            int userID = read.nextInt();
            read.nextLine(); // consume newline

            Member m = getMemberById(userID);
            if (m == null) {
                System.out.println("Unknown user ID.");
                continue;
            }
            user(m); // enter user menu
        }
    }

    // user menu
    static void user(Member member) {
        System.out.println("\nAccessing User ID: " + member.getID()
                + ", Name: " + member.getName());

        while (true) {
            userMenu();
            String choice = read.nextLine().trim();

            switch (choice) {
                case "1": // Borrow
                    if (member.borrowOne()) {
                        totalRevenue += Member.FEE;
                        globalBorrowOps++;
                        System.out.println("Book borrowed successfully. Fee +0.50");
                        System.out.printf("Currently borrowed: %d | Fees this session: %.2f%n",
                                member.getBorrowedCount(), member.getSessionFees());
                    } else {
                        System.out.println("You have reached the maximum number of borrowed books (" + MAX_BORROW + ").");
                    }
                    break;
            
                case "2": // Return
                    if (member.returnOne()) {
                        globalReturnOps++;
                        System.out.println("Book returned successfully.");
                        System.out.printf("Currently borrowed: %d%n",
                                member.getBorrowedCount());
                    } else {
                        System.out.println("No books to return.");
                    }
                    break;

                case "3": // Session details
                    System.out.println("\n-- User Session Details --");
                    member.displayStatistics();
                    break;
                // Return to main menu
                case "4":
                    System.out.println("Returning to Main Menu..."); //Main Menu
                return;
                // Exit
                case "5":
                    System.out.println("Exiting program. Goodbye!");
                    System.exit(0);
                    break;
                // Invalid option
                case "6":
                    System.out.println("Switching to Admin Menu...");
                    admin();
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    // List Admin menu
    static void adminMenu() {
        System.out.println("\n=== ADMIN MENU ===");
        System.out.println("1. View All Users Statistics");
        System.out.println("2. View Total Revenue and Operations");
        System.out.println("3. Switch to User Menu");
        System.out.println("4. Exit");
        System.out.print("Choose (1-4): ");
    }

    // List User menu
    static void userMenu() {
        System.out.println("\n=== USER MENU ===");
        System.out.println("1. Borrow Book");
        System.out.println("2. Return Book");
        System.out.println("3. View Session Details");
        System.out.println("4. Return to Main Menu");
        System.out.println("5. Exit");
        System.out.println("6. Switch to Admin");
        System.out.print("Choose (1-6): ");
    }

    // Main
    public static void main(String[] args) {
        while (true) {
            System.out.print("Enter your role (admin/user): ");
            String role = read.nextLine().trim();
            // Role selection
            if (role.equalsIgnoreCase("admin")) {
                admin(); // enter admin menu
            } else if (role.equalsIgnoreCase("user")) {
                userFlow(); // Connect to user menu
            } else {
                System.out.println("Unknown role."); // invalid role
            }
        }
    }
}
