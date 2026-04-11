package All;

public class Customer2 {
    String name;
    String email;
    int contact;

    public Customer2(String name, String email, int contact) {
        this.name= name;
        this.email= email;
        this.contact = contact;
    }

    void showCustomerInfo(){
        System.out.println("Ad " + name +"; Elektron unvan " + email + "; Tel: "+ contact);
    }
}
