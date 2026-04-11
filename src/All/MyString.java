package All;

public class MyString {
    public String reversed(String soz) {
        String reversed = " ";
        for (int i = soz.length() - 1; i >= 0; i--) {
            reversed += soz.charAt(i);
        }
        return reversed;

    }

}
