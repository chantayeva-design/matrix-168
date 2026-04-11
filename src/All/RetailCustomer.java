package All;

public class RetailCustomer extends Customer2 {
    String fin;
    String birthDate;

    RetailCustomer(String fin, String birthDate, String email, String name, int contact){
        super(email, name, contact);
        this.fin=fin;
        this.birthDate=birthDate;
    }
    void showRetailCustomerInfo(){

        System.out.println(email+name+contact+fin+birthDate);

    }
}
