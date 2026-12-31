package java.collection.propertiesclass;

import java.io.*;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

/**
 *  java.util.Properties class provides method to get data from properties file and store data into properties file.
 *  It can be also use to get properties from System.
 *  property file is the text file which represents properties. A properties is a key value pair.
 *
 *  Properties class methods :
 *   1. setProperty() :  used to store key value pair
 *         public void setProperty(String key, String value)
 *
 *   2. getProperty() :  used value based on the key
 *          public String getProperty(String key)
 *
 *   3. load() : is used to popluate properties object using an input stream.
 *      public void load(InputStream in)
 *      public void load(Reader r)
 *
 *   4. store() : is used to store the contents of a properties object to an output stream.
 *      public void store(OutputStream out, String comment)
 *
 *
 *
 */


public class PropRead
{
    static  void propRead() throws IOException {
        String path = System.getProperty("user.dir");
        FileReader f = new FileReader(path + "/src/java.collection/propertiesclass"+ "/emp.properties");
        Properties p = new Properties();
        p.load(f);

        System.out.println("Trainer = " + p.getProperty("trainer"));
        System.out.println("Sponser = " + p.getProperty("sponser"));


        // get all property value

        Set s = p.entrySet();
        Iterator itr = s.iterator();
        while (itr.hasNext())
        {
            Map.Entry m = (Map.Entry)itr.next();
            System.out.println(m.getKey() + " = " + m.getValue());
        }
    }


    static void propWrite() throws IOException {
        Properties p = new Properties();
         p.setProperty("name","raj");
         p.setProperty("job","er");
         p.put("center","noida");

        FileOutputStream fout = new FileOutputStream(System.getProperty("user.dir") + "/src/java.collection/propertiesclass"+"/updateemp.properties");
           p.store(fout,"emp data");
           fout.close();
    }

    public static void main(String args[]) throws IOException
    {
        propRead();
        //propWrite();
    }
}
