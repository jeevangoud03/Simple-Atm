import java.util.*;
public class HDFCBankService implements BankService{

    private HashMap<String,Integer> pinstore=new HashMap<>();
    private HashMap<String,Account> accountstore=new HashMap<>();

    public HDFCBankService(){
        pinstore.put("1111",1234);
        accountstore.put("1111",new Account(10000));
    }

    @Override
    public boolean authenticate(Card card,int pin){
        return pinstore.containsKey(card.getCardNumber()) && pinstore.get(card.getCardNumber())==pin;
    }

    @Override
    public Account getAccount(Card card){
        return accountstore.get(card.getCardNumber());
    }
}