package oopsadvance.io.readwriteclasses;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * File class worked with file and directory
 */
class Writer
{
    void disp() throws IOException
    {
        File file = new File("test.txt");   // There is no actual file created by the File class. The File class only represents the path of a file or directory; it is used to point to the file location, not to create the file itself.

        // 1. create new file
        if (file.createNewFile()) {
            System.out.println("File created: " + file.getName());
        } else {
            System.out.println("File already exists");
        }

        // 2. Check file exists
        if (file.exists()) {
            System.out.println("File exists");
        }

        // 3. Get file name
        System.out.println("File Name: " + file.getName());

        // 4. Get file path
        System.out.println("File Path: " + file.getPath());

        // 5. Get absolute path
        System.out.println("Absolute Path: " + file.getAbsolutePath());

        System.out.println("File Folder Name : " + file.getParentFile());

        // 6. Get file size
        System.out.println("File Size: " + file.length() + " bytes");
        System.out.println("File Size: " + file.length()/(1024*1024) + " mb");

        // 7. Check if it is a file
        if (file.isFile()) {
            System.out.println("This is a file");
        }

        // Create directory
        File folder = new File("TestFolder");

        if (folder.mkdir()) {
            System.out.println("Directory created");
        } else {
            System.out.println("Directory already exists");
        }


        // 8. Check if it is a directory
        if (folder.isDirectory()) {
            System.out.println("This is a directory");
        }



        // 9. Create file inside the directory
        File myfile = new File(folder, "myfile.txt");
           myfile.createNewFile();


        System.out.println("File Folder Name => " +  myfile.getParentFile() );


        String stre = "My name is raj from noida";

        FileWriter fw = new FileWriter(myfile);
          fw.write(stre);
          fw.close();

      // 10. rename folder and file

        File newFolder = new File("MyFolder");
        boolean folderRenamed = folder.renameTo(newFolder);

        if (folderRenamed) {

            File renameMyfile = new File(newFolder, "myfile.txt");

            File newFile = new File(newFolder, "Tfile.txt");

            boolean fileRenamed = renameMyfile.renameTo(newFile);

            System.out.println("File renamed: " + fileRenamed);

        } else {
            System.out.println("Folder rename failed");
        }



        // 10. Delete file
//        if (file.delete()) {
//            System.out.println("File deleted successfully");
//        }


        // 11. Delete directory
//        if (folder.delete()) {
//            System.out.println("Directory deleted successfully");
//        }


    }
}

public class Test
{
   public static void main(String args[]) throws IOException {
       Writer w = new Writer();
        w.disp();
   }
}
