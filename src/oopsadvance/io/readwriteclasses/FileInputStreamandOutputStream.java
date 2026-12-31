package oopsadvance.io.readwriteclasses;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * FileOutputStream → writes bytes into a file.
 * FileInputStream → reads bytes from a file.
 * getBytes() converts String into byte array because streams work with bytes.
 * read() returns byte value; (char) converts it back to a character.
 *
 *  public abstract int read()   => It return -1 to denote the end of stream
 *
 *
 *
 */
public class FileInputStreamandOutputStream
{
        void write () throws IOException
        {
            FileOutputStream output = new FileOutputStream("myfile.txt");

            String data = "My name is Raj from Noida";

            output.write(data.getBytes());

            output.close();

            System.out.println("Data written successfully");

        }


       void read() throws IOException
       {
           FileInputStream input = new FileInputStream("myfile.txt");

           int ch;

           while ((ch = input.read()) != -1) {

               System.out.print((char) ch);

           }

           input.close();
       }



    public static void main(String args[]) throws IOException {
        FileInputStreamandOutputStream fios = new FileInputStreamandOutputStream();
           fios.write();
           fios.read();
    }
}
