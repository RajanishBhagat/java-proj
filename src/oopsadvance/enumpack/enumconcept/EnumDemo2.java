package oopsadvance.enumpack.enumconcept;

public class EnumDemo2
{
    enum Level {
        LOW,
        MEDIUM,
        HIGH
    }

    public static void main(String[] args) {
//        Level myVar = Level.MEDIUM;
//        System.out.println(myVar);


        //The enum type has a values() method, which returns an array of all enum constants.
        for (Level myVar : Level.values()) {
            System.out.println(myVar);
        }
    }
}
