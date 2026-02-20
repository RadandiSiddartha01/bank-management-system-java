import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
sc.nextLine();  // to clear buffer
String name = sc.nextLine();

System.out.print("Enter Account Number: ");
int accNo = sc.nextInt();

System.out.print("Enter Initial Balance: ");
double balance = sc.nextDouble();
git config --global user.name "Siddartha Radandi"
git config --global user.email "radandisiddu05@gmail.com@gmail.com"
BankAccount account = new BankAccount(name, accNo, balance);

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    double wit = sc.nextDouble();
                    account.withdraw(wit);
                    break;

                case 3:
                    account.displayAccount();
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}