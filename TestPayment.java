public class TestPayment {
    public static void main(String[] args) {

        CreditCardPayment Cash = new CreditCardPayment();
        BankTransferPayment Bank = new BankTransferPayment();

        Cash.pay(3000);
        Bank.pay(5000);
    }
}
