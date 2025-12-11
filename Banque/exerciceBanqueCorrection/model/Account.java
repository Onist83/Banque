package exerciceBanqueCorrection.model;

import java.math.BigDecimal;

public class Account {

    private double balance = 0; //sold

    public BigDecimal getBalance() {
        return BigDecimal.valueOf(balance);
    }
    //Deposer
    public void deposit(double amount) {
        balance+=amount;
    }

    // Method pour retirer ou virement
    public boolean withdraw(double amount) {
        if(amount <= balance){
            balance-=amount;
            return true;
        }
        return false;
    }


}
