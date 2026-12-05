import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        boolean infiniteLoop = true;
        double[] accountBalance = new double[1000];
        String[] accountName = new String[1000];
        int option, size = 100;

    while (infiniteLoop) {
        System.out.println("Welcome to Coding Banking Sevices");
        System.out.println("Banking Menu");
        System.out.println("Select any one option from below");
        System.out.println("1-> Add Customer");
        System.out.println("2-> Change Customer Name");
        System.out.println("3-> Check account Balance");
        System.out.println("4-> Update account balance");
        System.out.println("5-> Summary of all account");
        System.out.println("6-> Quit");  
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your option to proceed ahead ");

        option = sc.nextInt();
        if (option == 1) {
            System.out.print("\nAdd Customer \nMenu->");

            sc.nextLine();

            System.out.print("\nEnter Customer Name:");
            String name = sc.nextLine();
            System.out.print("\nEnter Opening Balance Account");
            double amt = sc.nextDouble();
            accountBalance[size] = amt;

            System.out.println("Account created Succesfully. \n");
            System.out.println("Account Details:- \n");
            System.out.println("Account Number:" + (size));
            System.out.println("Account Name:" + accountName[size]);
            System.out.println("Account Balance:" + accountBalance[size] + "Rs \n");

            System.out.println("===============================")
            size = size + 1;

        } else if (option == 2) {
            System.out.print("\nChange Customer Name \nMenu->");
            System.out.print("\nEnter Account Number:");

            int accountIndex = sc.nextInt();
            sc.nextLine();

            if (accountIndex > size) {
                System.out.println("Account does not exist.");
                System.out.println("Teminating...");
            } else {
                temp = accountName[accountIndex];
                    System.out.print("Enter the new name: ");
                    String name = sc.nextLine();
                    accountName[accountIndex] = name;
                    System.out.println("Name is successfully updated from " + temp + " to " + name + ". \n");
                }
			System.out.println("=================================");
            } else if (option == 3) {

                System.out.print("\nCheck Account Balance \nMenu->");
                System.out.print("\nEnter Account Number:");

                int accountIndex;
                accountIndex = sc.nextInt();

                if (accountIndex > size) {
                    System.out.println("Account does not exist.");
                    System.out.println("Teminating...");
                } else {
                    System.out.println(
                        accountName[accountIndex] + " yourbalance is " + accountBalance[accountIndex] + "Rs.");
                }

            System.out.println("=================================");
            } else if (option == 4) {
                System.out.print("\nUpdate Account Balance \nMenu->");
                System.out.print("\nEnter Account Number:");

                int accountIndex;
                accountIndex = sc.nextInt();

                if (accountIndex > size) {
                    System.out.println("Account does not exist");
                    System.out.println("Teminating...");  
                } else {
                    System.out.println("Enter the amount to be deposited");
                    double amt = sc.nextDouble();

                    accountBalance[accountIndex] += amt;
                    System.out.println(accountName[accountIndex] + " your updated balance is " + accountBalance[accountIndex] + "Rs. \n ");
                }
                System.out.println("=================================");
                } else if (option == 5) {
                    System.out.println("Account registered\n");

                    for (int i = 100; i < size; i++) {
                        System.out.println("Account Number: " + i + " Account Name: " + accountName[i] + ", Balance: " + accountBalance[i] + "Rs. \n")
                       
                    }
                System.out.println("=================================");
                } else if (option == 6) {

                    System.out.println("Terminating...");
                    System.out.println("Developrd & Managed by Aashish@Codingal");
                    System.out.println("Built with in India");
                    infiniteLoop = false;

                } else {
                    System.out.println("\n Invalid input.");
                    System.out.println("Terminating...");
                    System.out.println("Developrd & Managed by Aashish@Codingal");
                    System.out.println("Built with in India");
                    System.exit(0);
                
                }

                }
                }

                
    }