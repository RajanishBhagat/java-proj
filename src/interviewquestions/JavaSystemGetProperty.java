package interviewquestions;

import java.util.Properties;
import java.util.Set;

public class JavaSystemGetProperty
{
    public static void main(String[] args)
    {

        Properties prop = System.getProperties();
        Set<Object> keySet = prop.keySet();
        for (Object obj : keySet)
        {
            System.out.println( obj.toString() + " = " + System.getProperty(obj.toString()));
        }

        String userdir = System.getProperty("user.dir");
        System.out.println("User Directory => " + userdir);

        System.out.println("Operating System Name => " + System.getProperty("os.name"));

    }
}
