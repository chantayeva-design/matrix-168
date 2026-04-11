package All;

public class CooperateCustomer extends Customer2 {
    String tin;
    String openDate;
    CooperateCustomer (String tin, String openDate, String email, String name, int contact){
        super(email, name, contact);
        this.tin=tin;
        this.openDate=openDate;
    }
    void showCooperateCustomerInfo(){

        System.out.println(email+" "+name+ " " +contact+ " " +tin+ " " +openDate);

    }

}
