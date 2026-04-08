package Mentor.Lesson13;

import Mentor.CodeWars;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
//--------------task1------------------------------
//        List<Student> students = new ArrayList<>();
//
//        students.add(new Student(1, "Ali", 3.5));
//        students.add(new Student(2, "Leyla", 2.8));
//        students.add(new Student(3, "Murad", 3.9));
//        double maxGpa = 0;
//        for (Student s : students) {
//            System.out.println(s);
//            if (s.getGpa() > maxGpa) {
//                maxGpa = s.getGpa();
//            }
//        }
//
//        System.out.println("Max GPA: " + maxGpa);


        //---------task2-----------

//        ArrayList<Integer> reqem = new ArrayList<>();
//
//        for (int i = 0; i < 5; i++) {
//            System.out.println("Eded daxil edin: ");
//            int eded = scanner.nextInt();
//            reqem.add(eded);
//        }
//
//        for (int n : reqem) {
//            System.out.print("[" + n + "]");
//        }
//        int sum = 0;
//        for (int n : reqem) {
//            sum += n;
//        }
//        System.out.println("Ededlerin cemi: " + sum);

        //---------- Task3--------

      /*  ArrayList<Integer> reqem = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            System.out.println("Eded daxil edin: ");
            int eded = scanner.nextInt();
            reqem.add(eded);
        }
        int max = reqem.get(0);
        for (int n : reqem) {
            if (max < n) {
                max = n;
            }
        }
        System.out.println("En boyuk eded: " + max);
        int min = reqem.get(0);
        for (int n : reqem) {
            if (min > n) {
                min = n;
            }
        }
        System.out.println("En kichik eded: " + min);
*/
        //======= Task4 =======

       /* ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 12, 24, 18, 13, 15));

        ArrayList<Integer> newList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) % 2 == 0) {
                newList.add(list.get(i));
            }
        }
        for (int n : newList) {
            System.out.println(n);
        }
*/


        //=========== Task5 =========
     /*   ArrayList<String> adSiyahisi = new ArrayList<>();

        for(int i=0;i<5;i++){
            System.out.println("Ad daxil et: ");
            String ad = scanner.next();
            adSiyahisi.add(ad);
        }
        for(String n:adSiyahisi){
            System.out.println(n);
        }
        System.out.println("Birinci elave olunmush ad: " + adSiyahisi.getFirst() +
                "\n Sonuncu elave olunmush ad: " + adSiyahisi.getLast());
        adSiyahisi.remove(2);
        for(String n:adSiyahisi){
            System.out.println(n);
        }
*/


        //========== TAsk 6===========
       /* LinkedList<Integer> list = new LinkedList<>(List.of(10, 11, 12, 13, 14, 15, 16));
        LinkedList<Integer> tersList = new LinkedList<>();
        for (int i = list.size()-1; i >= 0; i--) {
            tersList.add(list.get(i));
        }
        for(int n:tersList){
            System.out.println(n);
        }
*/
        //============Task 7=========
       /* HashSet<String> sozler = new HashSet<>();

        for (int i = 0; i < 8; i++) {
            System.out.print("Söz daxil et: ");
            String soz = scanner.next();
            sozler.add(soz);
        }

        System.out.println("Təkrarsız sözlər:");
        System.out.println(sozler);
*/


        // ===========Task 8 =========

       /* HashSet<Integer> set1 = new HashSet<>(Set.of(1, 2, 3, 4, 5, 6));
        HashSet<Integer> set2 = new HashSet<>(Set.of(4, 5, 6, 7, 8, 9));

        // təkrarlanan elementləri saxlamaq üçün set
        HashSet<Integer> tekrarSet = new HashSet<>(set1);

        // set1-də olmayan elementləri çıxarırıq → yalnız təkrar qalanlar qalır
        tekrarSet.retainAll(set2);

        System.out.println("Təkrarlanan elementlər: " + tekrarSet);
*/

        //======= Task 9 ======
       /* HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<3;i++){
            System.out.println("Ad daxil et: ");
            String ad = scanner.next();
            System.out.println("Yash daxil et: ");
            int yash = scanner.nextInt();
            map.put(ad, yash);
        }
        System.out.println("Hamısı:");
        for (String key : map.keySet()) {
            System.out.println(key + " = " + map.get(key));
        }
        */

        //====== Task 10====== buna bax

       /* System.out.print("Cümlə daxil et: ");
        String cumle = scanner.nextLine();

        // sözləri boşluğa görə parçala
        String[] sozler = cumle.split("\\s+");

        HashMap<String, Integer> saylar = new HashMap<>();

        for (String soz : sozler) {
            // əgər söz artıq varsa → sayını artır
            if (saylar.containsKey(soz)) {
                saylar.put(soz, saylar.get(soz) + 1);
            } else {
                saylar.put(soz, 1);
            }
        }
        for (String key : saylar.keySet()) {
            System.out.println(key + " = " + saylar.get(key));
        }

        */


        //======= Task 11==========
      /*  Queue<String> queue = new LinkedList<>();


        for (int i = 0; i < 5; i++) {
            System.out.print("Ad daxil et: ");
            String ad = scanner.next();
            queue.add(ad);
        }

        System.out.println("Queue-dən çıxarmaq və çap etmək:");

        while (!queue.isEmpty()) {
            String ad = queue.poll();
            System.out.println(ad);
        }

       */


        //======Task 12=======
/*
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < 5; i++) {
            System.out.print("Eded daxil et: ");
            int eded = scanner.nextInt();
            queue.add(eded);
        }
        System.out.println(queue.peek());
        System.out.println(queue.poll());

 */


        //======== Stack ========
        System.out.print("Daxil et: ");
        String input = scanner.nextLine();

        Stack<Character> stack = new Stack<>();
        boolean duzgun = true;

        for (char c : input.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    duzgun = false;
                    break;
                } else {
                    stack.pop();
                }
            }
        }

        if (!stack.isEmpty()) duzgun = false;

        if (duzgun) {
            System.out.println("Mötərizələr düzgün yazılıb ✅");
        } else {
            System.out.println("Mötərizələr düzgün deyil ❌");
        }
    }
}















