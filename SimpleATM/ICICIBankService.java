import java.util.*;
public class ICICIBankService implements BankService{

    private HashMap<String,Integer> pinstore=new HashMap<>();
    private HashMap<String,Account> accountstore=new HashMap<>();

    public ICICIBankService(){
        pinstore.put("1357",2341);
        accountstore.put("1357",new Account(1000));
    }

    @Override
    public boolean authenticate(Card card,int pin){
        return pinstore.containsKey(card.getCardNumber()) && pinstore.get(card.getCardNumber()) == pin;
    }
    @Override
    public Account getAccount(Card card){
        return accountstore.get(card.getCardNumber());
    }
}