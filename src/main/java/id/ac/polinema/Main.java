package id.ac.polinema;

import id.ac.polinema.model.Customer;
import id.ac.polinema.model.InsufficientBalanceException;
import id.ac.polinema.model.SavingsAccount;
import id.ac.polinema.model.CheckingAccount;
import id.ac.polinema.repository.InMemoryAccountRepository;
import id.ac.polinema.ui.BankMiniFrame;

public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new BankMiniFrame().setVisible(true));
    }
}
