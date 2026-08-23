
import java.util.*;

public class App {

    private static final Scanner sc = new Scan ner(System.in);

    public static void main(String[] args) {

        ArrayList<Admin> admins = new ArrayList<>();
        ArrayList<Customer> customers = new ArrayList<>();
        ArrayList<Task> tasks = new ArrayList<>();

        Admin admin = new Admin();
        admin.setAdminId(1);
        admin.setName("Admin");
        admin.setEmail("admin@gmail.com");
        admin.setPassword("admin123");
        admins.add(admin);

        System.out.println("TO DO LIST");

        while (true) {
            System.out.println("\n1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> {
                    Admin loggedInAdmin = loginAdmin(admins);
                    if (loggedInAdmin != null) {
                        loggedInAdmin.displayAdminInfo();
                        adminMenu(customers);
                    }
                }
                case 2 -> {
                    Customer loggedInCustomer = loginCustomer(customers);
                    if (loggedInCustomer != null) {
                        loggedInCustomer.displayCustomerInfo();
                        customerMenu(tasks);
                    }
                }
                case 3 -> {
                    System.out.println("Thank You.");
                    return;
                }
                default ->
                    System.out.println("Invalid Choice");
            }
        }
    }

    private static void adminMenu(ArrayList<Customer> customers) {
        while (true) {
            System.out.println("\nADMIN MENU");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Delete Customer");
            System.out.println("4. Logout");
            System.out.print("Enter Option: ");

            int option = readInt();

            switch (option) {
                case 1 ->
                    addCustomer(customers);
                case 2 ->
                    viewCustomers(customers);
                case 3 ->
                    deleteCustomer(customers);
                case 4 -> {
                    return;
                }
                default ->
                    System.out.println("Invalid Option.");
            }
        }
    }

    private static void customerMenu(ArrayList<Task> tasks) {
        while (true) {
            System.out.println("\nMENU");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter Option: ");

            int option = readInt();

            switch (option) {
                case 1 -> {
                    System.out.print("Enter Task: ");
                    String title = sc.nextLine();

                    tasks.add(new Task(title));

                    System.out.println("Task Added Successfully.");
                }
                case 2 -> {
                    if (tasks.isEmpty()) {
                        System.out.println("No Tasks Available.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            tasks.get(i).displayTask();
                        }
                    }
                }
                case 3 -> {
                    if (tasks.isEmpty()) {
                        System.out.println("No Tasks Available.");
                    } else {

                        System.out.print("Enter Task Number: ");
                        int index = readInt();

                        if (index >= 1 && index <= tasks.size()) {

                            tasks.get(index - 1).completeTask();
                            System.out.println("Task Completed.");

                        } else {

                            System.out.println("Invalid Task Number.");
                        }
                    }
                }
                case 4 -> {
                    if (tasks.isEmpty()) {
                        System.out.println("No Tasks Available.");
                    } else {

                        System.out.print("Enter Task Number: ");
                        int delete = readInt();

                        if (delete >= 1 && delete <= tasks.size()) {

                            tasks.remove(delete - 1);
                            System.out.println("Task Deleted.");

                        } else {

                            System.out.println("Invalid Task Number.");
                        }
                    }
                }
                case 5 -> {
                    return;
                }
                default ->
                    System.out.println("Invalid Option.");
            }
        }
    }

    private static Admin loginAdmin(ArrayList<Admin> admins) {
        System.out.print("Enter Admin Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();

        for (Admin admin : admins) {
            if (admin.getEmail().equals(email) && admin.getPassword().equals(password)) {
                System.out.println("Admin Login Successful.");
                return admin;
            }
        }

        System.out.println("Invalid Admin Credentials.");
        return null;
    }

    private static Customer loginCustomer(ArrayList<Customer> customers) {
        if (customers.isEmpty()) {
            System.out.println("No customers have been added yet.");
            return null;
        }

        System.out.print("Enter Customer Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Customer Password: ");
        String password = sc.nextLine();

        for (Customer customer : customers) {
            if (customer.getEmail().equals(email) && customer.getPassword().equals(password)) {
                System.out.println("Customer Login Successful.");
                return customer;
            }
        }

        System.out.println("Invalid Customer Credentials.");
        return null;
    }

    private static void addCustomer(ArrayList<Customer> customers) {
        Customer customer = new Customer();
        customer.setCustomerId(nextCustomerId(customers));

        System.out.print("Enter Customer Name: ");
        customer.setName(sc.nextLine());

        System.out.print("Enter Customer Email: ");
        String email = sc.nextLine();

        if (findCustomerByEmail(customers, email) != null) {
            System.out.println("Customer already exists with this email.");
            return;
        }

        customer.setEmail(email);

        System.out.print("Enter Customer Password: ");
        customer.setPassword(sc.nextLine());

        customers.add(customer);
        System.out.println("Customer Added Successfully.");
    }

    private static void viewCustomers(ArrayList<Customer> customers) {
        if (customers.isEmpty()) {
            System.out.println("No Customers Available.");
            return;
        }

        for (Customer customer : customers) {
            customer.displayCustomerInfo();
        }
    }

    private static void deleteCustomer(ArrayList<Customer> customers) {
        if (customers.isEmpty()) {
            System.out.println("No Customers Available.");
            return;
        }

        System.out.print("Enter Customer ID to Delete: ");
        int customerId = readInt();

        Customer customer = findCustomerById(customers, customerId);

        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        customers.remove(customer);
        System.out.println("Customer Deleted Successfully.");
    }

    private static Customer findCustomerByEmail(ArrayList<Customer> customers, String email) {
        for (Customer customer : customers) {
            if (customer.getEmail().equals(email)) {
                return customer;
            }
        }
        return null;
    }

    private static Customer findCustomerById(ArrayList<Customer> customers, int customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId() == customerId) {
                return customer;
            }
        }
        return null;
    }

    private static int nextCustomerId(ArrayList<Customer> customers) {
        int nextId = 1;

        for (Customer customer : customers) {
            if (customer.getCustomerId() >= nextId) {
                nextId = customer.getCustomerId() + 1;
            }
        }

        return nextId;
    }

    private static int readInt() {
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }
}
