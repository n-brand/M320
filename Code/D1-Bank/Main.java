public class Main {

    public static void main(String[] args) {
        Bank bank = new Bank("UBS");
        Account marlenAccount = new Account("Marlen", 500.0);
        Account nicolasAccount = new Account("Nicolas", 120.0);

        System.out.println(bank.getName());
        System.out.println("Marlen: " + marlenAccount.getBalance());
        System.out.println("Nicolas: " + nicolasAccount.getBalance());

        marlenAccount.deposit(100.0);
        System.out.println("Marlen after deposit: " + marlenAccount.getBalance());

        bank.transfer(marlenAccount, nicolasAccount, 200.0);
        System.out.println("Marlen after transfer: " + marlenAccount.getBalance());
        System.out.println("Nicolas after transfer: " + nicolasAccount.getBalance());

        double amount = 50.0;
        String name = marlenAccount.getOwner();
        System.out.println(name + " deposits " + amount);
        marlenAccount.deposit(amount);
    }
}
