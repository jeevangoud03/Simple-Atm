public interface BankService{

     boolean authenticate(Card card,int pin);
    Account getAccount(Card card);
}