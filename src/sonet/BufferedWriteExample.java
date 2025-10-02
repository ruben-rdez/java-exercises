package sonet;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriteExample {
    public static void main(String[] args) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("BuffOutput.txt"))){
            writer.write("Tutsis and Sukis");
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}
