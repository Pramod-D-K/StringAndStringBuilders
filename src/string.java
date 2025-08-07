import java.util.Arrays;

public class string {
    public static void main(String[] args) {
        String s1= "P";
        String z3= new String(s1);
        String s2= new String("Hello");
        String s3= String .valueOf(10);
        String s4= Integer.toString(10);
        String z1= Character.toString('d');
        String s5 = Arrays.toString(new int[10]);
        s1= s1+"A";
        System.out.println(s1.equals(s2));
        char ch = s1.charAt(0);
        // Split
        String []s6= s1.split("[,.;]+");
        char []s7= s1.toCharArray();
        char []s8 = s1.replaceAll("[, .;]","").toCharArray();
        String z4= s2.substring(2);
        System.out.println(s2.contains("P"));
        System.out.println(s1.equals(s1));
        System.out.println(!s1.equals(s1));
        System.out.println(s1.equalsIgnoreCase(s2));
        int ind = s2.indexOf("P");

        s1.toUpperCase();
        s1.toLowerCase();

    }
}
