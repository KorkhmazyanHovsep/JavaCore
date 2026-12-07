package bookexamples.chapter14;

class HierDemo3_Gen<T> {
    T ob;

    HierDemo3_Gen(T o) {
        ob = o;
    }

    T getob() {
        return ob;
    }
}

class HierDemo3_Gen2<T> extends HierDemo3_Gen<T> {
    HierDemo3_Gen2(T o) {
        super(o);
    }
}

class HierDemo3 {
    public static void main(String args[]) {
        HierDemo3_Gen<Integer> iOb = new HierDemo3_Gen<Integer>(88);
        HierDemo3_Gen2<Integer> iOb2 = new HierDemo3_Gen2<Integer>(99);
        HierDemo3_Gen2<String> strOb2 = new HierDemo3_Gen2<String>("Generics Test");

        if (iOb2 instanceof HierDemo3_Gen2<?>)
            System.out.println("iOb2 is instance of HierDemo3_Gen2");
        if (iOb2 instanceof HierDemo3_Gen<?>)
            System.out.println("iOb2 is instance of HierDemo3_Gen");

        System.out.println();

        if (strOb2 instanceof HierDemo3_Gen2<?>)
            System.out.println("strOb2 is instance of HierDemo3_Gen2");
        if (strOb2 instanceof HierDemo3_Gen<?>)
            System.out.println("strOb2 is instance of HierDemo3_Gen");

        System.out.println();

        if (iOb instanceof HierDemo3_Gen2<?>)
            System.out.println("iOb is instance of HierDemo3_Gen2");
        if (iOb instanceof HierDemo3_Gen<?>)
            System.out.println("iOb is instance of HierDemo3_Gen");
    }
}
