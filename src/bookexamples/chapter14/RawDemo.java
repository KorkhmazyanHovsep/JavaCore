package bookexamples.chapter14;

class RawDemo_Gen<T> {
    T ob;

    RawDemo_Gen(T o) {
        ob = o;
    }

    T getob() {
        return ob;
    }
}

class RawDemo {
    public static void main(String args[]) {
        RawDemo_Gen<Integer> iOb = new RawDemo_Gen<Integer>(88);
        RawDemo_Gen<String> strOb = new RawDemo_Gen<String>("Generics Test");
        RawDemo_Gen raw = new RawDemo_Gen(Double.valueOf(98.6));

        double d = (Double) raw.getob();
        System.out.println("value: " + d);

        strOb = raw;
        String str = strOb.getob();

        raw = iOb;
        d = (Double) raw.getob();
    }
}
