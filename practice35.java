public class practice35 {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("Good");
        sb.append("Morning");
        System.out.println(sb);
        StringBuilder sa=new StringBuilder("ja");
        sa.insert(1,"av");
        System.out.println(sa);
        StringBuilder sc=new StringBuilder("thereisaredrose");
        sc.delete(5,11);
        System.out.println(sc);
        StringBuilder sd=new StringBuilder("vimya is a girl");
        sd.reverse();
        System.out.println(sd);
        StringBuilder se=new StringBuilder("she is not a good girl");
        se.length();
        System.out.println(se);
        StringBuilder sf=new StringBuilder("java programming");
        System.out.println(sf.charAt(2));
        StringBuilder sg=new StringBuilder("i am hungry");
        System.out.println(sg.length());
        System.out.println(sg.capacity());
        StringBuilder sh=new StringBuilder("bariyani is a food");
        sh.setCharAt(1,'i');
        System.out.println(sh);
        
    }
}
