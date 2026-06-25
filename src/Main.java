import civiceye.module1.Module1Demo;
import civiceye.module2.Module2Demo;
import civiceye.module3.Module3Demo;
import civiceye.module4.Module4Demo;
import civiceye.module5.Module5Demo;
import civiceye.module6.Module6Demo;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * CivicEye console application.
 *
 * Login first, then choose a module to run from the menu.
 * The app no longer auto-executes every algorithm demo on startup.
 */
public class Main {

    private static final Map<String, Account> USERS = new HashMap<>();

    static {
        USERS.put("admin", new Account("admin123", "ADMIN"));
        USERS.put("operator", new Account("op123", "OPERATOR"));
        USERS.put("analyst", new Account("ana123", "ANALYST"));
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            printBanner();
            AccountSession session = login(scanner);
            if (session == null) {
                System.out.println("Access denied. Exiting CivicEye.");
                return;
            }

            showOverview(session);
            dashboardLoop(scanner, session);
        }
    }

    private static void printBanner() {
        System.out.println("============================================================");
        System.out.println("   CivicEye -- Smart City Incident Monitoring & Response Platform");
        System.out.println("============================================================");
        System.out.println("  Login first, then choose a module to execute.");
        System.out.println("============================================================\n");
    }

    private static AccountSession login(Scanner scanner) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            Account account = USERS.get(username);
            if (account != null && account.password.equals(password)) {
                System.out.println("\nLogin successful. Welcome, " + username + " (" + account.role + ").\n");
                return new AccountSession(username, account.role);
            }

            System.out.println("Invalid credentials. Attempts remaining: " + (3 - attempt));
        }
        return null;
    }

    private static void showOverview(AccountSession session) {
        System.out.println("CIVICEYE PLATFORM OVERVIEW");
        System.out.println("CivicEye models a smart city monitoring platform that manages:");
        System.out.println("* Traffic incidents and road infrastructure issues");
        System.out.println("* Public complaints and emergency alerts");
        System.out.println("* Field response teams and equipment allocation");
        System.out.println("* City service performance analytics");
        System.out.println("\nThe authenticated user is: " + session.username + " | Role: " + session.role);
        System.out.println("Choose a module below to execute the required algorithm set.\n");
    }

    private static void dashboardLoop(Scanner scanner, AccountSession session) {
        while (true) {
            printMenu();
            int choice = readInt(scanner, "Select an option: ");
            System.out.println();

            switch (choice) {
                case 1 -> runModule("Incident Indexing & Retrieval", Module1Demo::run, scanner);
                case 2 -> runModule("Complaint Analytics & Range Queries", Module2Demo::run, scanner);
                case 3 -> runModule("City Connectivity & Response Routing", Module3Demo::run, scanner);
                case 4 -> runModule("Emergency Route Optimization", Module4Demo::run, scanner);
                case 5 -> runModule("Incident Ranking & Report Sorting", Module5Demo::run, scanner);
                case 6 -> runModule("Response Scheduling & Resource Planning", Module6Demo::run, scanner);
                case 7 -> {
                    System.out.println("Launching all CivicEye modules...\n");
                    Module1Demo.run();
                    Module2Demo.run();
                    Module3Demo.run();
                    Module4Demo.run();
                    Module5Demo.run();
                    Module6Demo.run();
                    pause(scanner);
                }
                case 8 -> {
                    showOverview(session);
                    pause(scanner);
                }
                case 0 -> {
                    System.out.println("Exiting CivicEye. Session closed.");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.\n");
            }
        }
    }

    private static void printMenu() {
        System.out.println("============================================================");
        System.out.println("                       CIVICEYE DASHBOARD");
        System.out.println("============================================================");
        System.out.println("1. Incident Indexing & Retrieval");
        System.out.println("2. Complaint Analytics & Range Queries");
        System.out.println("3. City Connectivity & Response Routing");
        System.out.println("4. Emergency Route Optimization");
        System.out.println("5. Incident Ranking & Report Sorting");
        System.out.println("6. Response Scheduling & Resource Planning");
        System.out.println("7. Run All Modules");
        System.out.println("8. View Platform Overview");
        System.out.println("0. Exit");
        System.out.println("============================================================");
    }

    private static void runModule(String moduleName, Runnable moduleRunner, Scanner scanner) {
        System.out.println("Executing: " + moduleName + "\n");
        moduleRunner.run();
        pause(scanner);
    }

    private static void pause(Scanner scanner) {
        System.out.println("\nPress Enter to return to the dashboard...");
        scanner.nextLine();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static final class Account {
        final String password;
        final String role;

        Account(String password, String role) {
            this.password = password;
            this.role = role;
        }
    }

    private static final class AccountSession {
        final String username;
        final String role;

        AccountSession(String username, String role) {
            this.username = username;
            this.role = role;
        }
    }
}
