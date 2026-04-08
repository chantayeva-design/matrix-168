package Lesson18;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class MyFile {

    public void writeFile(String fileName, String content, boolean append) throws MyCompileException {
        if (fileName == null) {
            throw new MyCompileException("File name cannot be null");
        }
        try (FileWriter fw = new FileWriter(fileName, append)) {
            fw.write("Hello world");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public String readFile(String fileName) throws MyCompileException {

        if (fileName == null) {
            throw new MyCompileException("File name cannot be null");
        }

        StringBuilder content = new StringBuilder();

        try (FileReader fr = new FileReader(fileName)) {
            int ch;
            while ((ch = fr.read()) != -1) {
                content.append((char) ch);
            }
        } catch (IOException e) {
            throw new MyCompileException("Error reading file");
        }

        return content.toString();
    }

//    String readFile(String fileName,String content) throws MyCompileException {
//        if (fileName == null) {
//            throw new MyCompileException("File name cannot be null");
//        }
//        try (FileReader fr = new FileReader(fileName)) {
//            fr.read();
//        } catch (IOException e) {
//            System.out.println(e.getMessage());
//        }
//        return "fkkj";
//    }


}
