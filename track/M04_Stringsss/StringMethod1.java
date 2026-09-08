
public class StringMethod1 {

    public static void main(String[] args) {

        String str = "KodNest Technologies";

        System.out.println(str);
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());

        System.out.println(str.charAt(3));
        // System.out.println(str.charAt(99));

        System.out.println(str.contains("Nest"));       // true
        System.out.println(str.contains("nest"));       // false

        System.out.println(str.startsWith("Kod"));      // true
        System.out.println(str.startsWith("Nest"));     // false

        System.out.println(str.endsWith("ies"));        // true
        System.out.println(str.endsWith("Kod"));        // false

        System.out.println(str.indexOf('K'));           // 0
        System.out.println(str.indexOf('e'));           // 4
        System.out.println(str.indexOf('Z'));           // -1

        System.out.println(str.length());

        System.out.println(str.replace('e', 'A'));

        System.out.println(str.substring(5));           // Technologies
        System.out.println(str.substring(5, 14));       // st Techno
    }
}
