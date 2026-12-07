package bookexamples.chapter14;

class HierDemo_Gen<T> {
    T ob;

    HierDemo_Gen(T o) {
        ob = o;
    }

    T getob() {
        return ob;
    }
}

class HierDemo_Gen2<T, V> extends HierDemo_Gen<T> {
    V ob2;

    HierDemo_Gen2(T o, V o2) {
        super(o);
        ob2 = o2;
    }

    V getob2() {
        return ob2;
    }
}

class HierDemo {
    public static void main(String args[]) {
        HierDemo_Gen2<String, Integer> x =
            new HierDemo_Gen2<String, Integer>("Value is: ", 99);
        System.out.print(x.getob());
        System.out.println(x.getob2());
    }
}
