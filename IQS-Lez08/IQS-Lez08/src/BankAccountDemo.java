public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount(1000.0);

        bankAccount.deposit(500.0);
        bankAccount.withdraw(100.0);

        System.out.println("Saldo atteso: 1.400,00");
        System.out.println("Saldo attuale: " + bankAccount.getBalance());

        BankAccount bankAccount1 = new BankAccount();
        System.out.println("Saldo del nuovo conto corrente: " + bankAccount1.getBalance());
    }
}
