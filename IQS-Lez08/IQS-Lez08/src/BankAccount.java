/**
 * Questa classe simula un generico conto corrente bancario
 * Il conto corrente può essere usato per depositare e prelevare denaro
 */

public class BankAccount {
    private double balance; // Il saldo attuale del conto corrente

    /**
     * Costruttore non parametrico
     * Crea un conto corrente con saldo 0
     */
    public BankAccount() {
        balance = 0.0;
    }

    /**
     * Costruttore parametrico
     * @param balance Il saldo iniziale del conto
     */
    public BankAccount(double balance) {
        this.balance = balance;
    }

    /**
     * Consente di depositare denaro
     * @param amount L'ammontare di danero da depositare
     */
    public void deposit(double amount) {
        double newBalance = balance + amount;
        balance = newBalance;
    }

    /**
     * Consente di prelevare del denaro
     * @param amount L'ammontare di denaro da prelevare. Attenzione non verifica che l'importo sia disponibile
     */
    public void withdraw(double amount) {
        balance = balance - amount;
    }

    /**
     * Consente di ottenere il saldo del conto corrente
     * @return Il saldo corrente
     */
    public double getBalance() {
        return balance;
    }
}
