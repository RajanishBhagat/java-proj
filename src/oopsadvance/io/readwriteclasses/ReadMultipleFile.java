package oopsadvance.io.readwriteclasses;

import java.io.*;
import java.util.Enumeration;
import java.util.Vector;

/**
 * SequenceInputStream class is used to read the data from the multiple files.
 * Constructor :
 *       SequenceInputStream(InputStream s1, InputStream s2) // With the help of we can read only 2 files
 *       SequenceInputStream(Enumeration e)                  // With the help of Enumeration object, we can read more than 2 files
 *
 * Enumeration :
 *   - Enumeration is an interface
 *   - Enumeration object can be get by calling elements() method of the vector class.
 *   - Syntax :
 *         public Enumeration elements();
 *   - Enumeration interface and Vector class belongs to java.util package.
 *
 */

class  SequenceInputStreamReadWrite
{
    void readTwoFiles() throws IOException {
          FileInputStream file1 = new FileInputStream("myfile.txt");
          FileInputStream file2 = new FileInputStream("newfile.txt");

          FileOutputStream output = new FileOutputStream("output.txt");

          SequenceInputStream seq = new SequenceInputStream(file1,file2);

          int ch;

          while ( (ch = seq.read()) != -1)
          {
              System.out.print((char)ch);
              output.write(ch);
          }

          file1.close();
          file2.close();
          output.close();
      }

    void readMultipleFilesWithEnumeration() throws IOException {
        FileInputStream file1 = new FileInputStream("myfile.txt");
        FileInputStream file2 = new FileInputStream("newfile.txt");
        FileInputStream file3 = new FileInputStream("newfile.txt");
        FileInputStream file4 = new FileInputStream("newfile.txt");

        FileOutputStream output = new FileOutputStream("output.txt");

        Vector v = new Vector();
        v.add(file1);
        v.add(file2);
        v.add(file3);
        v.add(file4);

        Enumeration e = v.elements();

        SequenceInputStream seq = new SequenceInputStream(e);

        int ch;

        while ( (ch = seq.read()) != -1)
        {
            System.out.print((char)ch);
            output.write(ch);
        }

        file1.close();
        file2.close();
        output.close();
    }


}

public class ReadMultipleFile
{
   public static void main(String argsp[]) throws IOException {
       SequenceInputStreamReadWrite sis = new SequenceInputStreamReadWrite();
               //   sis.readTwoFiles();
         sis.readMultipleFilesWithEnumeration();
   }

}
