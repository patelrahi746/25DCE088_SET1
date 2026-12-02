package club.app;
import club.model.*;
public class main{
    public static void main(String[] args){
        Membership m[]=new Membership[4];
         m[0] = new BasicMembership("Asha",3);
         m[1] = new BasicMembership("Ravi",3);
         m[2] = new BasicMembership("Meera",6);
         m[3] = new BasicMembership("Karan",12);
         for ( int i = 0 ; i < 4 ; i++){
            System.out.println("Created: " + m[i].receipt());
    }

try {
    BasicMembership b = new BasicMembership("Tina",0);
}
catch(InvalidDurationException e){
    System.out.println("Rejected :" + e.getMessage());
}

int days[]={20,15,30,10};
int pos[]={2,2,3,0};

for ( int i = 0; i < 4 ; i++){
    Membership temp = m[pos[i]];

    if(temp instanceof Freezable){
        Freezable f = (Freezable) temp;

   try {
    f.freeze(days[i]);
    system.out.println(temp.getName() + ": frozen" + days[i] + "day(s)" );
}

  catch(FreezeLimitException e){
    System.out.println(temp.getName() + ":" + e.getMessage());
  }
    }
else {
      System.out.println(temp.getName() + " : freezing not available for " + temp.type ());
}
}
    double total = 0 ;
    for ( int i = 0; i < 4 ; i++){
        total = total + m[i].totalFee();
    }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }
}