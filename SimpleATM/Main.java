
public class Main{

    public static void main(String[] args){
        BankService bankservice = new HDFCBankService();
        BankService bankservice1 = new ICICIBankService();

        Atm atm=new Atm(bankservice);
        Atm atm1=new Atm(bankservice1);

        Card card=new Card("1111");
        Card card1=new Card("1357");

        atm.withdraw(card,1234,5000); 
        atm1.withdraw(card1,2341,500); 
    }
}