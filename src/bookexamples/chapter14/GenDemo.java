package bookexamples.chapter14;

class GenDemo_Gen<T> {
    T ob;

    GenDemo_Gen(T o) {
        ob = o;
    }

    T getob() {
        return ob;
    }

    void showType() {
        System.out.println("Type of T is " + ob.getClass().getName());
    }
}

class GenDemo {
    public static void main(String args[]) {
        GenDemo_Gen<Integer> iOb = new GenDemo_Gen<Integer>(88);
        iOb.showType();
        int v = iOb.getob();
        System.out.println("value: " + v);

        System.out.println();

        GenDemo_Gen<String> strOb = new GenDemo_Gen<String>("Generics Test");
        strOb.showType();
        String str = strOb.getob();
        System.out.println("value: " + str);
    }
}
