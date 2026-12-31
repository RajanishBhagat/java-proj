package oopsadvance.stringclass;

public class StringConstructorsExample {

    public static void main(String[] args) {

        // 1. new String()
        String s1 = new String();
        System.out.println("s1 = [" + s1 + "]");

        // 2. new String(String s)
        String s2 = new String("Java");
        System.out.println("s2 = " + s2);

        // 3. new String(char[])
        char[] ch = {'H', 'e', 'l', 'l', 'o'};
        String s3 = new String(ch);
        System.out.println("s3 = " + s3);

        // 4. new String(byte[])
        byte[] b = {65, 66, 67, 68};
        String s4 = new String(b);
        System.out.println("s4 = " + s4);

        // 5. new String(StringBuilder)
        StringBuilder sb = new StringBuilder("Programming");
        String s5 = new String(sb);
        System.out.println("s5 = " + s5);

        // 6. new String(StringBuffer)
        StringBuffer sbf = new StringBuffer("Language");
        String s6 = new String(sbf);
        System.out.println("s6 = " + s6);
    }
}