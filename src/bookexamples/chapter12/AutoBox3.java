package bookexamples.chapter12;

import org.w3c.dom.ls.LSOutput;

public class AutoBox3 {
    public static void main(String[] args) {
        Integer IOb, IOb2;
        int i;

        IOb = 100;
        System.out.println("Original value of IOb: " + IOb);

        ++IOb;
        System.out.println("After ++IOb: " + IOb);

        IOb2 = IOb + (IOb / 3);
        System.out.println("IOb after expression: " + IOb2);

        i = IOb + (IOb / 3);
        System.out.println("i after expression: " + i);
    }


}
