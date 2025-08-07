public class stringbuilders {
    public static void main(String[] args) {
        StringBuilder a1= new StringBuilder();
        StringBuilder a2= new StringBuilder("hh");
        a2.append("dd");
        a2.append("aa");
        a2.insert(0,"XXX");//to insert String
        a2.insert(0,'A');// to insert char;
        //replace
        a2.setCharAt(0,'Z');
        System.out.println(a2);
        a2.replace(0,5,"pppp");
        a2.deleteCharAt(0);
        a2.delete(0,3);
        System.out.println(a2);
        String a3= "Pramod";
        StringBuilder a4= new StringBuilder(a3);
        System.out.println(a4);
        a4.reverse();
        System.out.println("Size  "+a4.length());
        a4.setLength(2);
        System.out.println("length  "+a4.length());
        a3= a4.toString();
        System.out.println(a3);
    }
}
