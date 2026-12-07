package bookexamples.chapter14;

class OverrideDemo_Gen<T> {
    T ob;

    OverrideDemo_Gen(T o) {
        ob = o;
    }

    T getob() {
        System.out.print("OverrideDemo_Gen's getob(): ");
        return ob;
    }
}

class OverrideDemo_Gen2<T> extends OverrideDemo_Gen<T> {
    OverrideDemo_Gen2(T o) {
        super(o);
    }

    T getob() {
        System.out.print("OverrideDemo_Gen2's getob(): ");
        return ob;
    }
}

class OverrideDemo {
    public static void main(String args[]) {
        OverrideDemo_Gen<Integer> iOb = new OverrideDemo_Gen<Integer>(88);
        OverrideDemo_Gen2<Integer> iOb2 = new OverrideDemo_Gen2<Integer>(99);
        OverrideDemo_Gen2<String> strOb2 = new OverrideDemo_Gen2<String>("Generics Test");

        System.out.println(iOb.getob());
        System.out.println(iOb2.getob());
        System.out.println(strOb2.getob());
    }
}
