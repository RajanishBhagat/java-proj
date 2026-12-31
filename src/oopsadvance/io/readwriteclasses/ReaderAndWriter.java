package oopsadvance.io.readwriteclasses;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*
 * FileWriter → writes characters into a file.
 * FileReader → reads characters from a file.
 *
 * FileReader is used to read text/character data from a file.
 *
 * read() returns the character value as an int.
 * (char) converts the returned int value back to a character.
 *
 * public int read() → reads a single character from the file.
 *
 * read() returns -1 to denote the end of the stream.
 *
 * FileReader works with characters, so we do not need getBytes()
 * or byte-to-character conversion like FileInputStream.
 */

class Write
{
    void write() throws IOException {
        File file = new File("dummyfolder","myfile.txt");

        // Create file if not exists
        file.createNewFile();

        String data = "My name is Raj from Noida";

        FileWriter writer = new FileWriter(file);

        writer.write(data);

      //  writer.write(data, 0 , data.length());

        writer.close();

        System.out.println("Data written successfully");
    }

}

class Read
{
    void read() throws IOException {
        File file = new File("dummyfolder","myfile.txt");

        FileReader reader = new FileReader(file);

        int ch;

        while ((ch = reader.read()) != -1) {

            System.out.print((char) ch);

        }

        reader.close();
    }

}

public class ReaderAndWriter
{
    public static void main(String args[]) throws IOException {
        Write w = new Write();
          w.write();

        Read r = new Read();
           r.read();

    }
}
