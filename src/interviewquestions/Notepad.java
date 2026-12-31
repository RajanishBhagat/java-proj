package interviewquestions;

import java.io.IOException;

public class Notepad
{
    public static void main(String[] args) {
        Runtime rs = Runtime.getRuntime();

        try {
           // rs.exec("gedit");
            rs.exec("Notes");
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }
}
