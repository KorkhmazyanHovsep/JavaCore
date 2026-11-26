package bookexamples.chapter12;

public class AutoBox2 {
    static int m(Integer v) {
        return v;
    }

    public static void main(String[] args) {
        Integer IOb = m(100);
        System.out.println(IOb);
    }
}
