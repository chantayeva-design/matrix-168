package Lesson21;

public class CustomStringBuilder {
    private char[] value;
    private int size;


    public CustomStringBuilder() {
        value = new char[16];
        size = 0;
    }

    public CustomStringBuilder(String str){
        this();
        append(str);

//        for(int i=0;i<str.length();i++){
//            char c = str.charAt(i);
//            System.out.println(c);
//        }
    }
   public void append(String str){
       if(str==null){
            return;
        }
       if (str.length()+size> value.length){
           resize(str.length()+size);
       }

       for (int i = 0; i < str.length(); i++) {
           value[size] = str.charAt(i);
           size++;
       }

//        if(str==null){
//            return;

//        }
//       int requiredSize = size + str.length();
//
//       // 3. yer çatmırsa → capacity 2 dəfə artır
//       if (requiredSize > value.length) {
//           int newCapacity = value.length * 2;
//
//
//           while (newCapacity < requiredSize) {
//               newCapacity *= 2;
//           }
//
//           char[] newArray = new char[newCapacity];
//
//
//           for (int i = 0; i < size; i++) {
//               newArray[i] = value[i];
//           }
//
//           value = newArray;
//       }
    }

    private void resize(int newCapacity){
            char[] newArray = new char[newCapacity];

            for (int i = 0; i < size; i++) {
                newArray[i] = value[i];
            }
            value = newArray;
        }

    public void reverse(){
        for (int i = 0; i < size / 2; i++) {
            char temp = value[i];
            value[i] = value[size - 1 - i];
            value[size - 1 - i] = temp;
        }
    }
    @Override
    public String toString(){
        return new String(value, 0, size);
    }




}
