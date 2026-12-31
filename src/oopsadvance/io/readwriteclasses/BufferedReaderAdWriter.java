package oopsadvance.io.readwriteclasses;

import java.io.*;

/**
 * BufferedReader class provides an additional function which is readLine() that is basically used for reading the complete line of text.
 *
 * BufferedWriter → writes text efficiently by using a buffer.
 * BufferedReader → reads text line by line efficiently using a buffer.
 *
 * public String readLine() reads a complete line instead of reading character by character.
 * It returns null to denote the end of stream.
 *
 *
 */
class WriterDemo
{
    void writer() throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("myfile.txt"));

        writer.write("My name is Raj from Noida");
        writer.newLine();
        writer.write("This is Java File Handling example");

        writer.close();

        System.out.println("Data written successfully");
    }
}

class ReaderDemo
{
    void reader() throws IOException {

        BufferedReader reader = new BufferedReader(new FileReader("myfile.txt"));

        String line;

        while ((line = reader.readLine()) != null) {

            System.out.println(line);

        }

        reader.close();
    }

}

public class BufferedReaderAdWriter
{
     public static void main(String args[]) throws IOException {
         WriterDemo writer = new WriterDemo();
            writer.writer();

         ReaderDemo readerDemo =   new ReaderDemo();
           readerDemo.reader();
     }
}
