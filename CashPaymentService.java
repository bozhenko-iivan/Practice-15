package ua.university;

public class CashPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Pay by cash: " + amount);
    }
}