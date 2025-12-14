package All;

public class Calculator
{
    boolean isPalindrom(int n) {

        int n1 = 0;
        int reqem;
        int ters = n;
        while (n != 0) {
            reqem = n % 10;
            n1 = n1 * 10 + reqem;
            n /= 10;
        }
        if (ters == n1) {
            System.out.println(n1 + " palindromdur");
            return true;
        } else
            System.out.println(n1 + " palindrom deyil");
        return false;
    }


}
