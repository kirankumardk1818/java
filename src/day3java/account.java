package day3java;

public class account {
        String name;
        double balance;

        account(String name, double balance) {
            this.name = name;
            this.balance = balance;
        }

        void display() {
            System.out.println("account Holder Name is " + this.name);
            System.out.println("account Balance is " + this.balance);
        }

        public static void main(String[] args) {
            new account("Hari", 5000).display();
        }
    }

