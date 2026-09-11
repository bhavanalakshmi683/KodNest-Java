
public class Pgmbuilder {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Raja");

        System.out.println(sb);

        String res = sb.toString();
        System.out.println(res);

        res.concat("Rani");
        System.out.println(res);
    }
}
