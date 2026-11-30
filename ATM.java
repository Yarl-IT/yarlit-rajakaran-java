import java.util.Scanner;

class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int balance = 10000;
        char choice;

        do {
            System.out.println("--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            
            System.out.print("Choose option: ");
            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Current Balance: " + balance);
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    int depositAmount = scanner.nextInt();
                    balance += depositAmount;
                    System.out.println("Updated Balance: " + balance);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    int withdrawAmount = scanner.nextInt();
                    if (withdrawAmount <= balance) {
                        balance -= withdrawAmount;
                        System.out.println("Updated Balance: " + balance);
                    } else {
                        System.out.println("Insufficient balance!");
                    }
                    break;
                default:
                    System.out.println("Invalid option! Please choose 1, 2, or 3.");
            }

            System.out.print("Do you want another operation? (y/n): ");
            choice = scanner.next().charAt(0);
            System.out.println(); 

        } while (choice == 'y' || choice == 'Y');

        System.out.println("Thank you! Have a nice day.");
        
        scanner.close();
    }
}
