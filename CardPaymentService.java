package ua.university;

public class CardPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Pay by card: " + amount);
    }
}