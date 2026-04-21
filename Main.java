package ua.university;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Reflection task1");
        ClassInfoPrinter.print(Book.class);

        System.out.println("Service factory task 2");
        PaymentService cardService = (PaymentService) ServiceFactory.create(CardPaymentService.class.getName());
        cardService.pay(1050.50);

        PaymentService cashService = (PaymentService) ServiceFactory.create(CashPaymentService.class.getName());
        cashService.pay(199.99);

        System.out.println("\nAnnotation runner task 3");
        SetupFlow flow = new SetupFlow();
        StepRunner.run(flow);
    }
}
