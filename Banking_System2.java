import java.util.*;
import java.io.*;

class User {
    String name;
    int pin;
    double balance;
    ArrayList<String> history;

    User(String name, int pin, double balance) {
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        this.history = new ArrayList<>();
    }
}

public class Banking_System2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();
    static final String file_name = "users.txt";

    public static void main(String[] args) {

        loadusers();

        System.out.println("1.Register");
        System.out.println("2.Login");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            register();
        }

        User currentuser = login();

        if (currentuser == null) {
            System.out.println("Invalid login");
            return;
        }

        System.out.println("Welcome " + currentuser.name);

        boolean isrunning = true;

        while (isrunning) {

            System.out.println("\n1.Show Balance");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Transaction History");
            System.out.println("5.Exit");
            System.out.print("Enter your option: ");

            int option = sc.nextInt();

            switch (option) {
                case 1 -> showbalance(currentuser);
                case 2 -> deposit(currentuser);
                case 3 -> withdraw(currentuser);
                case 4 -> showHistory(currentuser);
                case 5 -> {
                    saveusers();
                    System.out.println("Goodbye!");
                    isrunning = false;
                }
                default -> System.out.println("Invalid option");
            }
        }
    }

    static void register() {
        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Enter pin: ");
        int pin = sc.nextInt();

        System.out.print("Enter current balance: ");
        double balance = sc.nextDouble();

        users.add(new User(name, pin, balance));
        saveusers();

        System.out.println("Registered Successfully");
    }

    static User login() {
        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Enter pin: ");
        int pin = sc.nextInt();

        for (User u : users) {
            if (u.name.equals(name) && u.pin == pin) {
                return u;
            }
        }
        return null;
    }

    static void showbalance(User user) {
        System.out.println("Balance $: " + user.balance);
    }

    static void deposit(User user) {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount to deposit!!");
            return;
        }

        user.balance += amount;
        user.history.add("Deposited: $" + amount);

        saveusers();
        System.out.println("Deposited Successfully");
    }

    static void withdraw(User user) {
        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount");
        } else if (amount > user.balance) {
            System.out.println("Insufficient Balance");
        } else {
            user.balance -= amount;
            user.history.add("Withdrawn: $" + amount);

            saveusers();
            System.out.println("Withdrawal Successful");
        }
    }

    static void showHistory(User user) {
        if (user.history.isEmpty()) {
            System.out.println("No transactions");
        } else {
            for (String h : user.history) {
                System.out.println(h);
            }
        }
    }

    static void loadusers() {
        try {
            File file = new File(file_name);
            if (!file.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String name = data[0];
                int pin = Integer.parseInt(data[1]);
                double balance = Double.parseDouble(data[2]);

                users.add(new User(name, pin, balance));
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Error loading Users");
        }
    }

    static void saveusers() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(file_name));

            for (User u : users) {
                bw.write(u.name + "," + u.pin + "," + u.balance);
                bw.newLine();
            }

            bw.close();
        } catch (Exception e) {
            System.out.println("Error Saving User");
        }
    }
}