import java.sql.SQLException;
import java.util.ArrayList;
import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CriminalDAO dao = new CriminalDAO();

        while (true) {
            System.out.println("\n===== Criminal Record Management System =====");
            System.out.println("1. Add Criminal");
            System.out.println("2. View All Criminals");
            System.out.println("3. Search Criminal");
            System.out.println("4. Update Criminal");
            System.out.println("5. Delete Criminal");
            System.out.println("6. Sort Criminals");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        addCriminal(sc, dao);
                        break;
                    case 2:
                        viewAllCriminals(dao);
                        break;
                    case 3:
                        searchCriminal(sc, dao);
                        break;
                    case 4:
                        updateCriminal(sc, dao);
                        break;
                    case 5:
                        deleteCriminal(sc, dao);
                        break;
                    case 6:
                        sortCriminals(sc, dao);
                        break;
                    case 7:
                        System.out.println("Exiting system. Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void addCriminal(Scanner sc, CriminalDAO dao) throws SQLException {
        System.out.println("\n--- Add New Criminal ---");
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter gender (M/F/O): ");
        String gender = sc.nextLine();
        System.out.print("Enter crime type: ");
        String crimeType = sc.nextLine();
        System.out.print("Enter crime description: ");
        String crimeDesc = sc.nextLine();
        System.out.print("Enter arrest date (YYYY-MM-DD): ");
        String arrestDate = sc.nextLine();
        System.out.print("Enter prison term (years): ");
        int prisonTerm = sc.nextInt();
        sc.nextLine();

        Criminal c = new Criminal(0, name, age, gender, crimeType, crimeDesc, arrestDate, prisonTerm);
        dao.addCriminal(c);
    }

    private static void viewAllCriminals(CriminalDAO dao) throws SQLException, SQLException {
        System.out.println("\n--- All Criminal Records ---");
        ArrayList<Criminal> list = dao.getAllCriminals();
        if (list.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (Criminal c : list) {
                c.display();
            }
        }
    }

    private static void searchCriminal(Scanner sc, CriminalDAO dao) throws SQLException {
        System.out.println("\n--- Search Criminal ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Enter choice: ");
        int searchChoice = sc.nextInt();
        sc.nextLine();

        if (searchChoice == 1) {
            System.out.print("Enter criminal ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            Criminal c = dao.searchById(id);
            if (c != null) {
                c.display();
            } else {
                System.out.println("No criminal found with ID: " + id);
            }
        } else if (searchChoice == 2) {
            System.out.print("Enter criminal name: ");
            String name = sc.nextLine();
            ArrayList<Criminal> list = dao.searchByName(name);
            if (list.isEmpty()) {
                System.out.println("No criminals found with name: " + name);
            } else {
                for (Criminal c : list) {
                    c.display();
                }
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private static void updateCriminal(Scanner sc, CriminalDAO dao) throws SQLException {
        System.out.println("\n--- Update Criminal ---");
        System.out.print("Enter criminal ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Criminal c = dao.searchById(id);
        if (c == null) {
            System.out.println("No criminal found with ID: " + id);
            return;
        }

        System.out.println("Current details:");
        c.display();

        System.out.println("Enter new details (leave blank to keep current):");
        System.out.print("Name [" + c.name + "]: ");
        String name = sc.nextLine();
        if (!name.isEmpty()) c.name = name;

        System.out.print("Age [" + c.age + "]: ");
        String ageStr = sc.nextLine();
        if (!ageStr.isEmpty()) c.age = Integer.parseInt(ageStr);

        System.out.print("Gender [" + c.gender + "]: ");
        String gender = sc.nextLine();
        if (!gender.isEmpty()) c.gender = gender;

        System.out.print("Crime Type [" + c.crimeType + "]: ");
        String crimeType = sc.nextLine();
        if (!crimeType.isEmpty()) c.crimeType = crimeType;

        System.out.print("Crime Description [" + c.crimeDescription + "]: ");
        String crimeDesc = sc.nextLine();
        if (!crimeDesc.isEmpty()) c.crimeDescription = crimeDesc;

        System.out.print("Arrest Date [" + c.arrestDate + "]: ");
        String arrestDate = sc.nextLine();
        if (!arrestDate.isEmpty()) c.arrestDate = arrestDate;

        System.out.print("Prison Term [" + c.prisonTerm + "]: ");
        String prisonTermStr = sc.nextLine();
        if (!prisonTermStr.isEmpty()) c.prisonTerm = Integer.parseInt(prisonTermStr);

        dao.updateCriminal(c);
    }

    private static void deleteCriminal(Scanner sc, CriminalDAO dao) throws SQLException {
        System.out.println("\n--- Delete Criminal ---");
        System.out.print("Enter criminal ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        Criminal c = dao.searchById(id);
        if (c == null) {
            System.out.println("No criminal found with ID: " + id);
            return;
        }

        System.out.println("Record to delete:");
        c.display();

        System.out.print("Are you sure? (yes/no): ");
        String confirm = sc.nextLine();
        if (confirm.equalsIgnoreCase("yes")) {
            dao.deleteCriminal(id);
            System.out.println("Record deleted.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void sortCriminals(Scanner sc, CriminalDAO dao) throws SQLException {
        System.out.println("\n--- Sort Criminals ---");
        System.out.println("1. Sort by Age (ascending)");
        System.out.println("2. Sort by Age (descending)");
        System.out.println("3. Sort by Crime Type");
        System.out.println("4. Sort by Arrest Date (newest first)");
        System.out.print("Enter choice: ");
        int sortChoice = sc.nextInt();
        sc.nextLine();

        ArrayList<Criminal> list = null;
        String sortBy = "";

        switch (sortChoice) {
            case 1:
                list = dao.sortByAge(true);
                sortBy = "Age (ascending)";
                break;
            case 2:
                list = dao.sortByAge(false);
                sortBy = "Age (descending)";
                break;
            case 3:
                list = dao.sortByCrimeType();
                sortBy = "Crime Type";
                break;
            case 4:
                list = dao.sortByArrestDate();
                sortBy = "Arrest Date (newest first)";
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        System.out.println("\nCriminals sorted by " + sortBy + ":");
        if (list.isEmpty()) {
            System.out.println("No records found.");
        } else {
            for (Criminal c : list) {
                c.display();
            }
        }
    }
}