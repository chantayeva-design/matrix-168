package Mentor.Lesson14.task7;


import java.util.HashMap;
import java.util.Map;

public class

Main {
    public static void main(String[] args) {
        //Bir cümlə ver:
        //"java is easy and java is powerful"
        //
        //HashMap istifadə edərək hər sözün neçə dəfə təkrarlandığını tap.
        //Nəticəni belə göstər:
        //java = 2
        //is = 2
        //easy = 1


        String sentence = "java is easy and java is powerful";

        String[] words = sentence.split(" ");

        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            if (map.containsKey(word)) {
                map.put(word, map.get(word) + 1);
            } else {
                map.put(word, 1);
            }
        }

        for (String key : map.keySet()) {
            System.out.println(key + " = " + map.get(key));
        }






    }
}















