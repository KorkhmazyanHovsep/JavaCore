package bookexamples.chapter12;

import org.w3c.dom.ls.LSOutput;

public class UnboxingError {
    public static void main(String[] args) {
        Integer iOb = 1000;
        int i = iOb.byteValue();
        System.out.println(i);
    }
}
