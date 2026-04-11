package Lesson23;

import java.time.LocalDate;

public class Customer {
@PastOrPresent
    LocalDate birthDate;
@Size
    private String finCode;
    private String name;
    public String getFinCode(){
        return finCode;
    }
    public String setFinCode(){
        return finCode;
    }

    public String getName(){
        return name;
    }
    public String setName(){
        return name;
    }
Customer (LocalDate birthDate, String finCode, String name){
    this.birthDate=birthDate;
    this.finCode=setFinCode();
    this.name=setName();
}

}
