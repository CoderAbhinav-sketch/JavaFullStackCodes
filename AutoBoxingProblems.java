public class Q1 {
    static void main() {
        String s1 = new String("Java");
        String s2 = new String("Java");

        System.out.println(s1 == s2); // False
        System.out.println(s1.equals(s2));// True

        Integer a = 100;
        Integer b = 100;
        System.out.println(a==b); // True
        System.out.println(a.equals(b));//true
        /**
         Reason Integer Caching
         */
        Integer x = 200;
        Integer y = 200;
        System.out.println(a==b); // False
        System.out.println(a.equals(b));// True;

        Integer c = 127;
        Integer d = 127;
        System.out.println(a==b); // True
        System.out.println(a.equals(b));// True


    }
}
