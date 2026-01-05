public class Atm {

    private BankService bankService;

    public Atm(BankService bankService) {
        this.bankService = bankService;
    }

    public void withdraw(Card card, int pin, int amount) {
        if (!bankService.authenticate(card, pin)) {
            System.out.println("Authentication failed");
            return;
        }

        Account account = bankService.getAccount(card);
        account.withdraw(amount);
        System.out.println("Collect cash: " + amount);
        System.out.println("Remaining balance: " + account.getBalance());
    }
}

