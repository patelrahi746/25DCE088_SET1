package club.model;
public class BasicMembership extends Membership{
    public BasicMembership(string n, int m){
        super(n,m);
    }
    public BasicMembership(strin n){
        super(n);
    }
    public string type(){
        return "BASIC;
    }
        protected double monthlyFee(){
        return 1000;
        }
}


  