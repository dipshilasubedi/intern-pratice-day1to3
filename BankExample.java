
    class BankAccount {
        double balance = 5000;

        void deposit(double amount) {
            balance =balance + amount;
            System.out.println("Deposited: " + amount);
        }

        void withdraw(double amount) {
            if (amount <= balance) {
                balance = balance - amount;
                System.out.println("Withdrawn: " + amount);
            } else {
                System.out.println("Insufficient Balance");
            }
        }

        void display() {
            System.out.println("Current Balance: " + balance);
        }
    }

    public class BankExample {
        public static void main(String[] args) {
            BankAccount b = new BankAccount();
            b.deposit(2000);
            b.withdraw(1000);
            b.display();
        }
    }

