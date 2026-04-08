package Mentor.Lesson14.task5;



public class

Main {
    public static void main(String[] args) {

Calculator sum = Integer::sum;
//Calculator sum = (a,b)-> a+b;
Calculator chixma = (a,b)-> a-b;
Calculator vurma = (a,b)-> a*b;
        System.out.println("Toplama: "+sum.calculate(10,5) +
                "\nChixma: "+ chixma.calculate(10,5)+
                "\nVurma: " + vurma.calculate(10,5));







    }
}















