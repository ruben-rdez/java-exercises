package sonet;

import java.io.FileWriter;
import java.io.IOException;

public class WriteExample {
    public static void main(String[] args) {
        try(FileWriter writer = new FileWriter("output.txt")){
            writer.write("Hello, World!");
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}
