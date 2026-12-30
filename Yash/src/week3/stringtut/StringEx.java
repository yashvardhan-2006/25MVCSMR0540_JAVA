package week3.stringtut;

public class StringEx {
    public static void main(String[] args) {

        String a = new String("sai");
        String b = new String("sai");

        System.out.println(a == b);
        System.out.println(a.equals(b));

    }
}

/*

 String is Immutable, it creates new object
 2 ways to create object

 1) String Literal
 2) new keyword

 == checks address reference
 .equals  checks content value

 */